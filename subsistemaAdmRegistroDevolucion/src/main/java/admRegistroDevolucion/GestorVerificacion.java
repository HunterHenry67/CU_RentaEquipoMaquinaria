package admRegistroDevolucion;

import DTO_negocio.AccesorioDTO;
import DTO_negocio.CondicionesEquipoDTO;
import DTO_negocio.DañoDTO;
import DTO_negocio.DevolucionDTO;
import DTO_negocio.EquipoPorVerificarDTO;
import DTO_negocio.RevisionAccesorioDTO;
import DTO_negocio.UnidadFisicaDTO;
import DTO_negocio.UnidadRentadaDTO;
import Excepciones.NegocioException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import objetosNegocio.BO.ICondicionesEquipoBO;

class GestorVerificacion {

    static final String SIN_DAÑO = "SIN DAÑO";
    static final String DAÑO = "DAÑO";
    static final String PENDIENTE_DE_ENTREGA = "PENDIENTE DE ENTREGA";
    static final String FALTANTE = "FALTANTE";
    static final String ESTRUCTURA = "Estructura";
    static final String SISTEMA_HIDRAULICO = "Sistema hidráulico";
    static final String TREN_RODAJE = "Tren de rodaje";
    static final String MOTOR = "Motor";

    private final ICondicionesEquipoBO condicionesEquipoBO;
    private final List<CondicionesEquipoDTO> verificacionesTemporales = new ArrayList<>();

    GestorVerificacion(ICondicionesEquipoBO condicionesEquipoBO) {
        this.condicionesEquipoBO = condicionesEquipoBO;
    }

    List<EquipoPorVerificarDTO> equiposPorVerificar(DevolucionDTO devolucion, String nombreEquipo,
            String numeroEconomico) {
        List<EquipoPorVerificarDTO> equipos = new ArrayList<>();
        for (UnidadRentadaDTO unidadRentada : devolucion.getContratacion().getUnidadesRentadas()) {
            UnidadFisicaDTO unidad = unidadRentada.getUnidad();
            boolean coincideNombre = nombreEquipo == null || nombreEquipo.isBlank()
                    || (unidadRentada.getNombreEquipo() != null && unidadRentada.getNombreEquipo().toLowerCase()
                    .contains(nombreEquipo.trim().toLowerCase()));
            boolean coincideNumero = numeroEconomico == null || numeroEconomico.isBlank()
                    || (unidad.getNumeroEconomico() != null && unidad.getNumeroEconomico().toLowerCase()
                    .contains(numeroEconomico.trim().toLowerCase()));
            if (coincideNombre && coincideNumero) {
                List<AccesorioDTO> accesorios = accesoriosEntregados(devolucion, unidad.getNumeroEconomico());
                CondicionesEquipoDTO condiciones = obtenerCondiciones(devolucion.getFolio(), unidad.getNumeroEconomico());
                boolean verificado = condiciones != null && condiciones.getEstadoEstructura() != null
                        && condiciones.getEstadoSistemaHidraulico() != null && condiciones.getEstadoTrenRodaje() != null
                        && condiciones.getEstadoMotor() != null;
                equipos.add(new EquipoPorVerificarDTO(unidad, accesorios, verificado));
            }
        }
        return equipos;
    }

    List<AccesorioDTO> accesoriosEntregados(DevolucionDTO devolucion, String numeroEconomico) {
        if (numeroEconomico != null) {
            for (UnidadRentadaDTO unidadRentada : devolucion.getContratacion().getUnidadesRentadas()) {
                if (numeroEconomico.trim().equalsIgnoreCase(unidadRentada.getUnidad().getNumeroEconomico())) {
                    return new ArrayList<>(unidadRentada.getAccesorios());
                }
            }
        }
        return new ArrayList<>();
    }

    CondicionesEquipoDTO registrarCondiciones(String folio, CondicionesEquipoDTO condiciones) throws NegocioException {
        if (!validarCondiciones(condiciones)) {
            throw new NegocioException("Las condiciones del equipo no son válidas");
        }
        condiciones.setFolio(folio);
        CondicionesEquipoDTO actuales = obtenerCondiciones(folio, condiciones.getNumeroEconomico());
        if (actuales != null) {
            condiciones.setDaños(actuales.getDaños());
            condiciones.setRevisionesAccesorios(actuales.getRevisionesAccesorios());
            if (DAÑO.equals(actuales.getEstadoEstructura())) {
                condiciones.setEstadoEstructura(DAÑO);
            }
            if (DAÑO.equals(actuales.getEstadoSistemaHidraulico())) {
                condiciones.setEstadoSistemaHidraulico(DAÑO);
            }
            if (DAÑO.equals(actuales.getEstadoTrenRodaje())) {
                condiciones.setEstadoTrenRodaje(DAÑO);
            }
            if (DAÑO.equals(actuales.getEstadoMotor())) {
                condiciones.setEstadoMotor(DAÑO);
            }
        }
        guardarTemporal(condiciones);
        return condiciones;
    }

    DañoDTO registrarDaño(String folio, String numeroEconomico, DañoDTO daño) throws NegocioException {
        if (!validarDaño(daño)) {
            throw new NegocioException("Falta la descripción, el costo estimado o el responsable del daño");
        }
        CondicionesEquipoDTO condiciones = obtenerCondiciones(folio, numeroEconomico);
        if (condiciones == null) {
            condiciones = new CondicionesEquipoDTO();
            condiciones.setFolio(folio);
            condiciones.setNumeroEconomico(numeroEconomico);
        }
        String punto = daño.getPuntoRevision().trim();
        condiciones.getDaños().removeIf(anterior -> punto.equalsIgnoreCase(anterior.getPuntoRevision()));
        condiciones.getDaños().add(daño);
        if (ESTRUCTURA.equalsIgnoreCase(punto)) {
            condiciones.setEstadoEstructura(DAÑO);
        } else if (SISTEMA_HIDRAULICO.equalsIgnoreCase(punto)) {
            condiciones.setEstadoSistemaHidraulico(DAÑO);
        } else if (TREN_RODAJE.equalsIgnoreCase(punto)) {
            condiciones.setEstadoTrenRodaje(DAÑO);
        } else {
            condiciones.setEstadoMotor(DAÑO);
        }
        guardarTemporal(condiciones);
        return daño;
    }

    RevisionAccesorioDTO registrarAccesorioFaltante(DevolucionDTO devolucion, String numeroEconomico, Long idAccesorio,
            String estadoAccesorio, LocalDate fechaCompromiso) throws NegocioException {
        boolean pendiente = PENDIENTE_DE_ENTREGA.equals(estadoAccesorio);
        if (pendiente && !validarFechaCompromiso(fechaCompromiso)) {
            throw new NegocioException("La fecha compromiso debe de ser posterior a la fecha de devolución");
        }
        AccesorioDTO accesorio = null;
        for (AccesorioDTO entregado : accesoriosEntregados(devolucion, numeroEconomico)) {
            if (Objects.equals(entregado.getIdAccesorio(), idAccesorio)) {
                accesorio = entregado;
            }
        }
        if (accesorio == null) {
            throw new NegocioException("El accesorio no pertenece al equipo");
        }
        RevisionAccesorioDTO revision = new RevisionAccesorioDTO();
        revision.setAccesorio(accesorio);
        revision.setEstadoAccesorio(pendiente ? PENDIENTE_DE_ENTREGA : FALTANTE);
        revision.setFechaCompromiso(pendiente ? fechaCompromiso : null);
        revision.setCostoReposicion(pendiente ? null : accesorio.getCostoReposicion());
        CondicionesEquipoDTO condiciones = obtenerCondiciones(devolucion.getFolio(), numeroEconomico);
        if (condiciones == null) {
            condiciones = new CondicionesEquipoDTO();
            condiciones.setFolio(devolucion.getFolio());
            condiciones.setNumeroEconomico(numeroEconomico);
        }
        condiciones.getRevisionesAccesorios().removeIf(
                anterior -> Objects.equals(anterior.getAccesorio().getIdAccesorio(), idAccesorio));
        condiciones.getRevisionesAccesorios().add(revision);
        guardarTemporal(condiciones);
        return revision;
    }

    boolean todosVerificados(DevolucionDTO devolucion) {
        for (EquipoPorVerificarDTO equipo : equiposPorVerificar(devolucion, null, null)) {
            if (!Boolean.TRUE.equals(equipo.getVerificado())) {
                return false;
            }
        }
        return true;
    }

    List<DañoDTO> obtenerDaños(String folio) {
        List<DañoDTO> daños = new ArrayList<>();
        for (CondicionesEquipoDTO condiciones : verificacionesTemporales) {
            if (folio != null && folio.trim().equalsIgnoreCase(condiciones.getFolio())) {
                daños.addAll(condiciones.getDaños());
            }
        }
        return daños;
    }

    List<RevisionAccesorioDTO> obtenerAccesoriosConCargo(String folio) {
        List<RevisionAccesorioDTO> conCargo = new ArrayList<>();
        for (CondicionesEquipoDTO condiciones : verificacionesTemporales) {
            if (folio != null && folio.trim().equalsIgnoreCase(condiciones.getFolio())) {
                for (RevisionAccesorioDTO revision : condiciones.getRevisionesAccesorios()) {
                    if (FALTANTE.equals(revision.getEstadoAccesorio())) {
                        conCargo.add(revision);
                    }
                }
            }
        }
        return conCargo;
    }

    List<AccesorioDTO> obtenerAccesoriosDevueltos(DevolucionDTO devolucion) {
        List<AccesorioDTO> devueltos = new ArrayList<>();
        for (UnidadRentadaDTO unidadRentada : devolucion.getContratacion().getUnidadesRentadas()) {
            String numeroEconomico = unidadRentada.getUnidad().getNumeroEconomico();
            CondicionesEquipoDTO condiciones = obtenerCondiciones(devolucion.getFolio(), numeroEconomico);
            for (AccesorioDTO accesorio : accesoriosEntregados(devolucion, numeroEconomico)) {
                boolean conRevision = false;
                if (condiciones != null) {
                    for (RevisionAccesorioDTO revision : condiciones.getRevisionesAccesorios()) {
                        if (Objects.equals(revision.getAccesorio().getIdAccesorio(), accesorio.getIdAccesorio())) {
                            conRevision = true;
                        }
                    }
                }
                if (!conRevision) {
                    devueltos.add(accesorio);
                }
            }
        }
        return devueltos;
    }

    boolean guardar(String folio) {
        boolean guardadas = true;
        for (CondicionesEquipoDTO condiciones : verificacionesTemporales) {
            if (folio != null && folio.trim().equalsIgnoreCase(condiciones.getFolio())) {
                guardadas = condicionesEquipoBO.registrarCondiciones(condiciones) != null && guardadas;
            }
        }
        return guardadas;
    }

    boolean validarCondiciones(CondicionesEquipoDTO condiciones) {
        if (condiciones == null || condiciones.getNumeroEconomico() == null || condiciones.getNumeroEconomico().isBlank()) {
            return false;
        }
        for (String estado : Arrays.asList(condiciones.getEstadoEstructura(), condiciones.getEstadoSistemaHidraulico(),
                condiciones.getEstadoTrenRodaje(), condiciones.getEstadoMotor())) {
            if (!SIN_DAÑO.equals(estado) && !DAÑO.equals(estado)) {
                return false;
            }
        }
        return true;
    }

    boolean validarDaño(DañoDTO daño) {
        if (daño == null || daño.getPuntoRevision() == null) {
            return false;
        }
        String punto = daño.getPuntoRevision().trim();
        boolean puntoValido = ESTRUCTURA.equalsIgnoreCase(punto) || SISTEMA_HIDRAULICO.equalsIgnoreCase(punto)
                || TREN_RODAJE.equalsIgnoreCase(punto) || MOTOR.equalsIgnoreCase(punto);
        return puntoValido && daño.getDescripcion() != null && !daño.getDescripcion().isBlank()
                && daño.getCostoEstimado() != null && daño.getCostoEstimado() > 0
                && daño.getResponsable() != null && !daño.getResponsable().isBlank();
    }

    boolean validarFechaCompromiso(LocalDate fechaCompromiso) {
        return fechaCompromiso != null && fechaCompromiso.isAfter(LocalDate.now());
    }

    CondicionesEquipoDTO obtenerCondiciones(String folio, String numeroEconomico) {
        if (folio == null || numeroEconomico == null) {
            return null;
        }
        for (CondicionesEquipoDTO condiciones : verificacionesTemporales) {
            if (folio.trim().equalsIgnoreCase(condiciones.getFolio())
                    && numeroEconomico.trim().equalsIgnoreCase(condiciones.getNumeroEconomico())) {
                return condiciones;
            }
        }
        return null;
    }

    boolean guardarTemporal(CondicionesEquipoDTO condiciones) {
        if (condiciones == null) {
            return false;
        }
        verificacionesTemporales.removeIf(anteriores -> anteriores != condiciones
                && anteriores.getFolio() != null && anteriores.getFolio().equalsIgnoreCase(condiciones.getFolio())
                && anteriores.getNumeroEconomico() != null
                && anteriores.getNumeroEconomico().equalsIgnoreCase(condiciones.getNumeroEconomico()));
        if (!verificacionesTemporales.contains(condiciones)) {
            verificacionesTemporales.add(condiciones);
        }
        return true;
    }

    boolean quitarTemporal(String folio) {
        return folio != null
                && verificacionesTemporales.removeIf(condiciones -> folio.trim().equalsIgnoreCase(condiciones.getFolio()));
    }
}
