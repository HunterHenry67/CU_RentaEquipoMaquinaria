package admRegistroDevolucion;

import DTO_negocio.AccesorioDTO;
import DTO_negocio.CargosAdicionalesDTO;
import DTO_negocio.CondicionesEquipoDTO;
import DTO_negocio.ContratacionRentaDTO;
import DTO_negocio.DañoDTO;
import DTO_negocio.DevolucionDTO;
import DTO_negocio.EquipoPorVerificarDTO;
import DTO_negocio.ResumenDevolucionDTO;
import DTO_negocio.RevisionAccesorioDTO;
import Excepciones.NegocioException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import objetosNegocio.BO.CargosAdicionalesBO;
import objetosNegocio.BO.CondicionesEquipoBO;
import objetosNegocio.BO.ContratacionRentaBO;
import objetosNegocio.BO.DevolucionBO;
import objetosNegocio.BO.EquipoBO;
import objetosNegocio.BO.UnidadFisicaBO;

public class AdmRegistroDevolucion implements IadmRegistroDevolucion {

    private final GestorDevolucion gestorDevolucion;
    private final GestorVerificacion gestorVerificacion;
    private final GestorCargos gestorCargos;

    public AdmRegistroDevolucion() {
        this.gestorDevolucion = new GestorDevolucion(new ContratacionRentaBO(), new DevolucionBO(), new UnidadFisicaBO(),
                new EquipoBO());
        this.gestorVerificacion = new GestorVerificacion(new CondicionesEquipoBO());
        this.gestorCargos = new GestorCargos(new CargosAdicionalesBO());
    }

    @Override
    public List<ContratacionRentaDTO> buscarRentasActivas(String folio, String nombre) {
        return gestorDevolucion.buscarRentasActivas(folio, nombre);
    }

    @Override
    public DevolucionDTO registrarDevolucion(String folio, LocalDate fechaDevolucion, LocalTime horaDevolucion)
            throws NegocioException {
        ContratacionRentaDTO renta = gestorDevolucion.obtenerRenta(folio);
        if (!gestorDevolucion.puedeDevolverse(renta)) {
            throw new NegocioException("La renta no está activa o ya tiene una devolución en proceso");
        }
        return gestorDevolucion.crearDevolucion(renta, fechaDevolucion, horaDevolucion);
    }

    @Override
    public List<EquipoPorVerificarDTO> buscarEquiposPorVerificar(String folio, String nombreEquipo,
            String numeroEconomico) throws NegocioException {
        DevolucionDTO devolucion = gestorDevolucion.obtenerDevolucion(folio);
        return gestorVerificacion.equiposPorVerificar(devolucion, nombreEquipo, numeroEconomico);
    }

    @Override
    public CondicionesEquipoDTO registrarCondiciones(String folio, String numeroEconomico,
            CondicionesEquipoDTO condiciones) throws NegocioException {
        DevolucionDTO devolucion = gestorDevolucion.obtenerDevolucion(folio);
        if (condiciones != null) {
            condiciones.setNumeroEconomico(numeroEconomico);
        }
        return gestorVerificacion.registrarCondiciones(devolucion.getFolio(), condiciones);
    }

    @Override
    public DañoDTO registrarDaño(String folio, String numeroEconomico, String puntoRevision, String descripcion,
            Double costoEstimado, String responsable) throws NegocioException {
        DevolucionDTO devolucion = gestorDevolucion.obtenerDevolucion(folio);
        return gestorVerificacion.registrarDaño(devolucion.getFolio(), numeroEconomico,
                new DañoDTO(null, puntoRevision, descripcion, costoEstimado, responsable));
    }

    @Override
    public RevisionAccesorioDTO registrarAccesorioFaltante(String folio, String numeroEconomico, Long idAccesorio,
            String estadoAccesorio, LocalDate fechaCompromiso) throws NegocioException {
        DevolucionDTO devolucion = gestorDevolucion.obtenerDevolucion(folio);
        return gestorVerificacion.registrarAccesorioFaltante(devolucion, numeroEconomico, idAccesorio, estadoAccesorio,
                fechaCompromiso);
    }

    @Override
    public CargosAdicionalesDTO determinarCargos(String folio) throws NegocioException {
        DevolucionDTO devolucion = gestorDevolucion.obtenerDevolucion(folio);
        if (!gestorVerificacion.todosVerificados(devolucion)) {
            throw new NegocioException("Faltan equipos por verificar");
        }
        List<DañoDTO> daños = gestorVerificacion.obtenerDaños(devolucion.getFolio());
        List<RevisionAccesorioDTO> accesoriosConCargo = gestorVerificacion.obtenerAccesoriosConCargo(devolucion.getFolio());
        return gestorCargos.determinarCargos(devolucion, devolucion.getContratacion().getTarifaAcordada(), daños,
                accesoriosConCargo);
    }

    @Override
    public boolean confirmarCargos(String folio) throws NegocioException {
        return gestorCargos.confirmar(folio);
    }

    @Override
    public ResumenDevolucionDTO obtenerResumenDevolucion(String folio) throws NegocioException {
        DevolucionDTO devolucion = gestorDevolucion.obtenerDevolucion(folio);
        CargosAdicionalesDTO cargos = gestorCargos.obtenerCargos(devolucion.getFolio());
        if (cargos == null || !Boolean.TRUE.equals(cargos.getConfirmados())) {
            throw new NegocioException("Los cargos no se han confirmado");
        }
        List<DañoDTO> daños = gestorVerificacion.obtenerDaños(devolucion.getFolio());
        String estadoUnidad = gestorDevolucion.determinarEstadoUnidad(daños);
        List<AccesorioDTO> accesorios = gestorVerificacion.obtenerAccesoriosDevueltos(devolucion);
        return gestorDevolucion.armarResumen(devolucion, cargos, accesorios, estadoUnidad);
    }

    @Override
    public boolean cerrarDevolucion(String folio, String estadoUnidad, String estadoPago) throws NegocioException {
        DevolucionDTO devolucion = gestorDevolucion.obtenerDevolucion(folio);
        CargosAdicionalesDTO cargos = gestorCargos.obtenerCargos(devolucion.getFolio());
        if (cargos == null || !Boolean.TRUE.equals(cargos.getConfirmados())) {
            throw new NegocioException("Los cargos no se han confirmado");
        }
        List<DañoDTO> daños = gestorVerificacion.obtenerDaños(devolucion.getFolio());
        String estadoPermitido = gestorDevolucion.determinarEstadoUnidad(daños);
        if (GestorDevolucion.MANTENIMIENTO.equals(estadoPermitido)
                && !GestorDevolucion.MANTENIMIENTO.equals(estadoUnidad)) {
            throw new NegocioException("Con daños registrados la unidad debe quedar en MANTENIMIENTO");
        }
        List<AccesorioDTO> accesoriosDevueltos = gestorVerificacion.obtenerAccesoriosDevueltos(devolucion);
        boolean cerrada = gestorDevolucion.cerrar(devolucion, estadoUnidad, estadoPago, accesoriosDevueltos);
        boolean condicionesGuardadas = gestorVerificacion.guardar(devolucion.getFolio());
        boolean cargosGuardados = gestorCargos.guardar(devolucion.getFolio());
        gestorDevolucion.quitarTemporal(devolucion.getFolio());
        gestorVerificacion.quitarTemporal(devolucion.getFolio());
        gestorCargos.quitarTemporal(devolucion.getFolio());
        return cerrada && condicionesGuardadas && cargosGuardados;
    }
}
