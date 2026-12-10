package subsistemaRegistroMantenimiento;

import Excepciones.NegocioException;
import objetosNegocio.BO.DetalleDanioBO;
import objetosNegocio.BO.IDetalleDanioBO;
import objetosNegocio.BO.IMantenimientoBO;
import objetosNegocio.BO.IRegistroDanioBO;
import objetosNegocio.BO.ITrabajoMantenimientoBO;
import objetosNegocio.BO.IUnidadFisicaBO;
import objetosNegocio.BO.MantenimientoBO;
import objetosNegocio.BO.RegistroDanioBO;
import objetosNegocio.BO.TrabajoMantenimientoBO;
import objetosNegocio.BO.UnidadFisicaBO;
import DTO_negocio.CondicionOperativaDTO;
import DTO_negocio.DetalleDanioDTO;
import DTO_negocio.MantenimientoDTO;
import DTO_negocio.RegistroDanioDTO;
import DTO_negocio.TrabajoMantenimientoDTO;
import DTO_negocio.UnidadFisicaDTO;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Guarda de forma temporal, por unidad, el mantenimiento y los trabajos que captura el encargado. Al registrar el
 * mantenimiento pasa todo a los objetos de negocio, cambia el estado de la unidad y quita el mantenimiento temporal.
 */
class GestorMantenimiento {

    private static final String ATENDIDO = "Atendido";
    private static final String REPORTE_ATENDIDO = "Atendido";

    private final Map<Long, MantenimientoDTO> mantenimientosTemporales = new HashMap<>();
    private final IMantenimientoBO mantenimientoBO = MantenimientoBO.getInstance();
    private final ITrabajoMantenimientoBO trabajoMantenimientoBO = TrabajoMantenimientoBO.getInstance();
    private final IDetalleDanioBO detalleDanioBO = DetalleDanioBO.getInstance();
    private final IRegistroDanioBO registroDanioBO = RegistroDanioBO.getInstance();
    private final IUnidadFisicaBO unidadFisicaBO = UnidadFisicaBO.getInstance();

    MantenimientoDTO abrirMantenimiento(MantenimientoDTO mantenimiento) throws NegocioException {
        if (!fechaValida(mantenimiento.getFechaRealizacion())) {
            throw new NegocioException("La fecha de realización no puede ser posterior a hoy.");
        }
        return prepararTemporal(mantenimiento);
    }

    List<DetalleDanioDTO> consultarDanosPorAtender(Long idUnidad) {
        List<DetalleDanioDTO> danos = detalleDanioBO.consultarDanos(idUnidad);
        danos = aplicarTrabajosTemporales(idUnidad, danos);
        return filtrarPorAtender(danos);
    }

    TrabajoMantenimientoDTO guardarTrabajo(Long idUnidad, TrabajoMantenimientoDTO trabajo) throws NegocioException {
        MantenimientoDTO temporal = obtenerTemporal(idUnidad);
        List<DetalleDanioDTO> danos = detalleDanioBO.consultarDanos(idUnidad);
        danos = aplicarTrabajosTemporales(idUnidad, danos);
        if (temporal == null || !estaPendiente(trabajo.getIdDano(), danos)) {
            throw new NegocioException("La unidad no tiene mantenimiento abierto o el daño ya está atendido.");
        }
        return agregarTrabajoTemporal(idUnidad, trabajo);
    }

    CondicionOperativaDTO obtenerCondicionOperativa(Long idUnidad) {
        UnidadFisicaDTO unidad = unidadFisicaBO.obtenerUnidad(idUnidad);
        List<DetalleDanioDTO> danos = detalleDanioBO.consultarDanos(idUnidad);
        danos = aplicarTrabajosTemporales(idUnidad, danos);
        return new CondicionOperativaDTO(unidad, contarDanosAtendidos(danos), danos.size());
    }

    MantenimientoDTO registrarMantenimiento(MantenimientoDTO mantenimiento, String nuevoEstado) throws NegocioException {
        Long idUnidad = mantenimiento.getIdUnidad();
        MantenimientoDTO temporal = obtenerTemporal(idUnidad);
        if (temporal == null) {
            throw new NegocioException("La unidad no tiene mantenimiento abierto.");
        }
        // el tipo, la fecha y las observaciones vienen de lo último que capturó el encargado; los trabajos, del
        // mantenimiento temporal
        MantenimientoDTO guardado = mantenimientoBO.registrarMantenimiento(new MantenimientoDTO(null, idUnidad,
                mantenimiento.getTipoMantenimiento(), mantenimiento.getFechaRealizacion(),
                mantenimiento.getObservaciones(), new ArrayList<>(), null, null, null));
        List<TrabajoMantenimientoDTO> trabajosGuardados = new ArrayList<>();
        for (TrabajoMantenimientoDTO trabajo : temporal.getTrabajos()) {
            trabajo.setIdMantenimiento(guardado.getIdMantenimiento());
            trabajosGuardados.add(trabajoMantenimientoBO.registrarTrabajo(trabajo));
            detalleDanioBO.actualizarAtencion(trabajo.getIdDano(), trabajo.getResultado());
        }
        UnidadFisicaDTO unidad = unidadFisicaBO.actualizarEstado(idUnidad, nuevoEstado);
        quitarTemporal(idUnidad);
        List<DetalleDanioDTO> danos = detalleDanioBO.consultarDanos(idUnidad);
        if (todosAtendidos(danos)) {
            // ya no le quedan daños pendientes: el reporte de daños de la unidad queda atendido
            RegistroDanioDTO reporte = registroDanioBO.consultarReporte(idUnidad);
            registroDanioBO.actualizarEstado(reporte.getIdRegistroDanio(), REPORTE_ATENDIDO);
        }
        guardado.setTrabajos(trabajosGuardados);
        guardado.setDanosAtendidos(contarDanosAtendidos(danos));
        return completarResumen(guardado, unidad, danos);
    }

    private Boolean fechaValida(LocalDate fechaRealizacion) {
        return fechaRealizacion != null && !fechaRealizacion.isAfter(LocalDate.now());
    }

    private MantenimientoDTO prepararTemporal(MantenimientoDTO mantenimiento) {
        MantenimientoDTO previo = mantenimientosTemporales.get(mantenimiento.getIdUnidad());
        List<TrabajoMantenimientoDTO> trabajos = previo == null ? new ArrayList<>() : previo.getTrabajos();
        MantenimientoDTO temporal = new MantenimientoDTO(null, mantenimiento.getIdUnidad(),
                mantenimiento.getTipoMantenimiento(), mantenimiento.getFechaRealizacion(),
                mantenimiento.getObservaciones(), trabajos, null, null, null);
        mantenimientosTemporales.put(temporal.getIdUnidad(), temporal);
        return new MantenimientoDTO(null, temporal.getIdUnidad(), temporal.getTipoMantenimiento(),
                temporal.getFechaRealizacion(), temporal.getObservaciones(), temporal.getTrabajos(), null, null, null);
    }

    private MantenimientoDTO obtenerTemporal(Long idUnidad) {
        return mantenimientosTemporales.get(idUnidad);
    }

    private Boolean estaPendiente(Long idDano, List<DetalleDanioDTO> danos) {
        for (DetalleDanioDTO dano : danos) {
            if (dano.getIdDano().equals(idDano)) {
                return !dano.getAtendido();
            }
        }
        return false;
    }

    private TrabajoMantenimientoDTO agregarTrabajoTemporal(Long idUnidad, TrabajoMantenimientoDTO trabajo) {
        MantenimientoDTO temporal = mantenimientosTemporales.get(idUnidad);
        TrabajoMantenimientoDTO copia = new TrabajoMantenimientoDTO(null, null, trabajo.getIdDano(),
                trabajo.getTrabajoRealizado(), trabajo.getResultado());
        List<TrabajoMantenimientoDTO> trabajos = temporal.getTrabajos();
        trabajos.add(copia);
        temporal.setTrabajos(trabajos);
        return new TrabajoMantenimientoDTO(null, null, copia.getIdDano(), copia.getTrabajoRealizado(),
                copia.getResultado());
    }

    private List<DetalleDanioDTO> aplicarTrabajosTemporales(Long idUnidad, List<DetalleDanioDTO> danos) {
        MantenimientoDTO temporal = mantenimientosTemporales.get(idUnidad);
        if (temporal == null) {
            return danos;
        }
        Map<Long, String> resultados = new HashMap<>();
        for (TrabajoMantenimientoDTO trabajo : temporal.getTrabajos()) {
            resultados.put(trabajo.getIdDano(), trabajo.getResultado());
        }
        List<DetalleDanioDTO> aplicados = new ArrayList<>();
        for (DetalleDanioDTO dano : danos) {
            boolean atendido = dano.getAtendido() || ATENDIDO.equals(resultados.get(dano.getIdDano()));
            aplicados.add(new DetalleDanioDTO(dano.getIdDano(), dano.getDescripcion(), dano.getGravedad(), atendido));
        }
        return aplicados;
    }

    private List<DetalleDanioDTO> filtrarPorAtender(List<DetalleDanioDTO> danos) {
        List<DetalleDanioDTO> porAtender = new ArrayList<>();
        for (DetalleDanioDTO dano : danos) {
            if (!dano.getAtendido()) {
                porAtender.add(dano);
            }
        }
        return porAtender;
    }

    private Integer contarDanosAtendidos(List<DetalleDanioDTO> danos) {
        int atendidos = 0;
        for (DetalleDanioDTO dano : danos) {
            if (dano.getAtendido()) {
                atendidos++;
            }
        }
        return atendidos;
    }

    private Boolean todosAtendidos(List<DetalleDanioDTO> danos) {
        if (danos.isEmpty()) {
            return false;
        }
        for (DetalleDanioDTO dano : danos) {
            if (!dano.getAtendido()) {
                return false;
            }
        }
        return true;
    }

    private MantenimientoDTO completarResumen(MantenimientoDTO mantenimiento, UnidadFisicaDTO unidad,
            List<DetalleDanioDTO> danos) {
        mantenimiento.setUnidad(unidad);
        mantenimiento.setTotalDanos(danos.size());
        return mantenimiento;
    }

    private void quitarTemporal(Long idUnidad) {
        mantenimientosTemporales.remove(idUnidad);
    }
}
