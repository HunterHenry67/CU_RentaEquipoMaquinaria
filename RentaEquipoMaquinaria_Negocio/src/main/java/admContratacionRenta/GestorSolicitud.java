/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package admContratacionRenta;

import DTO_negocio.AccesorioDTO;
import DTO_negocio.CancelacionDTO;
import DTO_negocio.DecisionClienteDTO;
import DTO_negocio.EquipoDTO;
import DTO_negocio.EquipoSolicitadoDTO;
import DTO_negocio.EvaluacionTecnicaDTO;
import DTO_negocio.PeriodoSolicitadoDTO;
import DTO_negocio.RequisitoRentaDTO;
import DTO_negocio.ResultadoCancelacionDTO;
import DTO_negocio.SolicitudRentaDTO;
import DTO_negocio.UnidadFisicaDTO;
import Excepciones.NegocioException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import objetosNegocio.BO.ISolicitudRentaBO;

/**
 * La solicitud de renta mientras dura el trámite. Se guarda en la lista temporal y solo pasa al BO al cancelarla,
 * al registrar los requisitos y al formalizar la contratación.
 */
class GestorSolicitud {

    static final String REGISTRADA = "REGISTRADA";
    static final String EVALUADA = "EVALUADA";
    static final String COTIZADA = "COTIZADA";
    static final String REQUISITOS_CUMPLIDOS = "REQUISITOS CUMPLIDOS";
    static final String REQUISITOS_PENDIENTES = "REQUISITOS PENDIENTES";
    static final String ACEPTADA = "ACEPTADA";
    static final String FORMALIZADA = "FORMALIZADA";
    static final String CANCELADA = "CANCELADA";
    private static final String IDENTIFICACION = "Identificación oficial";
    private static final String DEPOSITO = "Depósito de garantía";

    private final ISolicitudRentaBO solicitudRentaBO;
    private final List<SolicitudRentaDTO> solicitudesTemporales = new ArrayList<>();
    private int siguienteFolio = 89241;

    GestorSolicitud(ISolicitudRentaBO solicitudRentaBO) {
        this.solicitudRentaBO = solicitudRentaBO;
    }

    // Si la solicitud ya tiene folio (el asesor regresó a cambiarla) se actualiza la misma
    SolicitudRentaDTO registrar(SolicitudRentaDTO solicitud) throws NegocioException {
        boolean completa = validarInformacionSolicitud(solicitud);
        boolean periodoValido = completa && validarPeriodo(solicitud.getPeriodo());
        if (!completa || !periodoValido) {
            throw new NegocioException("Datos incompletos o inválidos");
        }
        SolicitudRentaDTO anterior = solicitud.getFolio() == null ? null : obtenerSolicitud(solicitud.getFolio());
        if (anterior == null) {
            solicitud.setFolio(generarFolio());
            solicitud.setFechaSolicitud(LocalDate.now());
            solicitud.setEstadoSolicitud(REGISTRADA);
        } else {
            solicitud.setFechaSolicitud(anterior.getFechaSolicitud());
            solicitud.setEstadoSolicitud(anterior.getEstadoSolicitud());
            solicitud.setEquipoPropuesto(anterior.getEquipoPropuesto());
            solicitud.setAccesoriosPropuestos(anterior.getAccesoriosPropuestos());
        }
        PeriodoSolicitadoDTO periodo = solicitud.getPeriodo();
        periodo.setDiasRenta((int) ChronoUnit.DAYS.between(periodo.getFechaInicio(), periodo.getFechaFin()) + 1);
        guardarTemporal(solicitud);
        return copiar(solicitud);
    }

    SolicitudRentaDTO obtenerPorFolio(String folio) throws NegocioException {
        SolicitudRentaDTO solicitud = obtenerSolicitud(folio);
        if (solicitud == null) {
            throw new NegocioException("La solicitud no existe");
        }
        return solicitud;
    }

    boolean agregarEquipo(String folio, EquipoSolicitadoDTO equipo) throws NegocioException {
        if (obtenerSolicitud(folio) == null) {
            throw new NegocioException("La solicitud no existe");
        }
        return agregarEquipoSolicitado(folio, equipo);
    }

    ResultadoCancelacionDTO cancelar(String folio, String motivo) throws NegocioException {
        if (!validarDatosCancelacion(folio, motivo)) {
            return new ResultadoCancelacionDTO(false, "El folio y el motivo son obligatorios");
        }
        SolicitudRentaDTO solicitud = obtenerSolicitud(folio);
        if (solicitud == null) {
            return new ResultadoCancelacionDTO(false, "La solicitud que quiere cancelar no existe");
        }
        if (!puedeCancelarse(solicitud)) {
            return new ResultadoCancelacionDTO(false, "La solicitud ya no se puede cancelar");
        }
        CancelacionDTO cancelacion = crearCancelacion(folio, motivo);
        if (!solicitudRentaBO.cancelarSolicitud(cancelacion)) {
            throw new NegocioException("No se pudo registrar la cancelación");
        }
        quitarTemporal(folio);
        return new ResultadoCancelacionDTO(true, "La solicitud se canceló correctamente");
    }

    boolean actualizarEstado(String folio, String estado) {
        return cambiarEstadoTemporal(folio, estado);
    }

    boolean registrarPropuesta(String folio, EvaluacionTecnicaDTO evaluacion) {
        SolicitudRentaDTO solicitud = obtenerSolicitud(folio);
        if (solicitud == null || evaluacion == null) {
            return false;
        }
        asignarPropuesta(solicitud, evaluacion.getRecomendado(), evaluacion.getAccesorios());
        return cambiarEstadoTemporal(folio, EVALUADA);
    }

    boolean puedeCotizarse(SolicitudRentaDTO solicitud) {
        return solicitud != null && solicitud.getEquipoPropuesto() != null
                && List.of(EVALUADA, COTIZADA, REQUISITOS_PENDIENTES, REQUISITOS_CUMPLIDOS).contains(solicitud.getEstadoSolicitud());
    }

    boolean puedeVerificarRequisitos(SolicitudRentaDTO solicitud) {
        return solicitud != null
                && List.of(COTIZADA, REQUISITOS_PENDIENTES, REQUISITOS_CUMPLIDOS).contains(solicitud.getEstadoSolicitud());
    }

    boolean registrarRequisitos(SolicitudRentaDTO solicitud, List<RequisitoRentaDTO> requisitos) throws NegocioException {
        if (solicitud == null || requisitos == null) {
            throw new NegocioException("Los requisitos de la renta no son válidos");
        }
        List<RequisitoRentaDTO> aplican = determinarRequisitos(solicitud);
        if (!requisitosConocidos(requisitos, aplican)) {
            throw new NegocioException("La lista de requisitos trae valores repetidos o que no corresponden a la renta");
        }
        boolean cumple = cumpleRequisitos(requisitos, aplican);
        asignarRequisitos(solicitud, requisitos);
        cambiarEstadoTemporal(solicitud.getFolio(), cumple ? REQUISITOS_CUMPLIDOS : REQUISITOS_PENDIENTES);
        if (!solicitudRentaBO.registrarRequisitos(solicitud, requisitos)) {
            throw new NegocioException("No se pudieron registrar correctamente los requisitos");
        }
        return cumple;
    }

    // Folio, unidad y accesorios son obligatorios; el horario solo cuando se pide (aceptación parcial)
    boolean validarDatosAceptacion(String folio, UnidadFisicaDTO unidad, List<AccesorioDTO> accesorios, String horario, boolean pideHorario) {
        return folio != null && !folio.isBlank() && unidad != null && unidad.getIdUnidad() != null && accesorios != null
                && (!pideHorario || (horario != null && !horario.isBlank()));
    }

    boolean puedeAceptarse(SolicitudRentaDTO solicitud) {
        return solicitud != null && REQUISITOS_CUMPLIDOS.equals(solicitud.getEstadoSolicitud());
    }

    // Lo aceptado sale de lo propuesto y trae todos los accesorios obligatorios
    boolean validarAccesoriosAceptados(List<AccesorioDTO> accesorios, List<AccesorioDTO> propuestos) {
        if (accesorios == null || propuestos == null) {
            return false;
        }
        for (AccesorioDTO aceptado : accesorios) {
            if (!contiene(propuestos, aceptado)) {
                return false;
            }
        }
        for (AccesorioDTO propuesto : propuestos) {
            if (Boolean.TRUE.equals(propuesto.getEsObligatorio()) && !contiene(accesorios, propuesto)) {
                return false;
            }
        }
        return true;
    }

    DecisionClienteDTO registrarAceptacion(SolicitudRentaDTO solicitud, UnidadFisicaDTO unidad, List<AccesorioDTO> accesorios) {
        DecisionClienteDTO decision = decisionDeAceptacion(solicitud.getFolio(), accesorios, solicitud.getAccesoriosPropuestos());
        asignarAceptacion(solicitud, unidad, accesorios);
        cambiarEstadoTemporal(solicitud.getFolio(), ACEPTADA);
        return decision;
    }

    DecisionClienteDTO rechazar(String folio, String motivo) throws NegocioException {
        if (!validarDatosRechazo(folio, motivo)) {
            throw new NegocioException("El motivo del rechazo es obligatorio");
        }
        SolicitudRentaDTO solicitud = obtenerSolicitud(folio);
        if (solicitud == null) {
            throw new NegocioException("La solicitud no existe");
        }
        if (!puedeRechazarse(solicitud)) {
            throw new NegocioException("La solicitud ya no se puede rechazar");
        }
        DecisionClienteDTO decision = crearDecision(folio, "RECHAZA", motivo.trim());
        quitarTemporal(folio);
        return decision;
    }

    boolean puedeFormalizarse(SolicitudRentaDTO solicitud) {
        return solicitud != null && ACEPTADA.equals(solicitud.getEstadoSolicitud());
    }

    boolean formalizar(String folio) {
        SolicitudRentaDTO solicitud = obtenerSolicitud(folio);
        if (!puedeFormalizarse(solicitud) || !cambiarEstadoTemporal(folio, FORMALIZADA)) {
            return false;
        }
        return solicitudRentaBO.registrarSolicitud(solicitud) != null;
    }

    boolean descartarFormalizacion(String folio) {
        cambiarEstadoTemporal(folio, ACEPTADA);
        return solicitudRentaBO.descartarSolicitud(folio);
    }

    // ---------------------------------------------------------------- privados
    private boolean validarInformacionSolicitud(SolicitudRentaDTO solicitud) {
        return solicitud != null && solicitud.getCliente() != null && !vacio(solicitud.getNombreObra())
                && !vacio(solicitud.getDireccionObra()) && solicitud.getEquiposSolicitados() != null
                && !solicitud.getEquiposSolicitados().isEmpty();
    }

    private boolean validarPeriodo(PeriodoSolicitadoDTO periodo) {
        return periodo != null && periodo.getFechaInicio() != null && periodo.getFechaFin() != null
                && !periodo.getFechaFin().isBefore(periodo.getFechaInicio());
    }

    private boolean validarDatosCancelacion(String folio, String motivo) {
        return !vacio(folio) && !vacio(motivo);
    }

    private boolean puedeCancelarse(SolicitudRentaDTO solicitud) {
        return !FORMALIZADA.equals(solicitud.getEstadoSolicitud()) && !CANCELADA.equals(solicitud.getEstadoSolicitud());
    }

    private CancelacionDTO crearCancelacion(String folio, String motivo) {
        return new CancelacionDTO(folio, motivo.trim(), LocalDate.now());
    }

    // Los requisitos de la renta: identificación del cliente y el depósito de garantía del equipo propuesto
    private List<RequisitoRentaDTO> determinarRequisitos(SolicitudRentaDTO solicitud) {
        List<RequisitoRentaDTO> aplican = new ArrayList<>();
        aplican.add(new RequisitoRentaDTO(IDENTIFICACION, true, "Pendiente", null));
        EquipoDTO equipo = solicitud.getEquipoPropuesto();
        aplican.add(new RequisitoRentaDTO(DEPOSITO, true, "Pendiente", equipo == null ? null : equipo.getDepositoGarantia()));
        return aplican;
    }

    private boolean cumpleRequisitos(List<RequisitoRentaDTO> requisitos, List<RequisitoRentaDTO> aplican) {
        for (RequisitoRentaDTO aplica : aplican) {
            if (!Boolean.TRUE.equals(aplica.getEsObligatorio())) {
                continue;
            }
            RequisitoRentaDTO capturado = null;
            for (RequisitoRentaDTO requisito : requisitos) {
                if (requisito != null && aplica.getDescripcion().equalsIgnoreCase(requisito.getDescripcion())) {
                    capturado = requisito;
                }
            }
            if (capturado == null || !estaCumplido(capturado)) {
                return false;
            }
        }
        return true;
    }

    // Cada requisito capturado es uno de los que aplican y ninguno se repite
    private boolean requisitosConocidos(List<RequisitoRentaDTO> requisitos, List<RequisitoRentaDTO> aplican) {
        List<String> vistos = new ArrayList<>();
        for (RequisitoRentaDTO requisito : requisitos) {
            String descripcion = requisito == null || requisito.getDescripcion() == null ? "" : requisito.getDescripcion().trim().toLowerCase();
            boolean aplica = aplican.stream().anyMatch(a -> a.getDescripcion().trim().equalsIgnoreCase(descripcion));
            if (!aplica || vistos.contains(descripcion)) {
                return false;
            }
            vistos.add(descripcion);
        }
        return true;
    }

    private boolean estaCumplido(RequisitoRentaDTO requisito) {
        String estado = requisito.getEstadoRequisito() == null ? "" : requisito.getEstadoRequisito().trim();
        return "Cumplida".equalsIgnoreCase(estado) || "Cubierto".equalsIgnoreCase(estado);
    }

    // ACEPTA si se quedan todos los accesorios propuestos; si quitó alguno, ACEPTA PARCIAL
    private DecisionClienteDTO decisionDeAceptacion(String folio, List<AccesorioDTO> accesorios, List<AccesorioDTO> propuestos) {
        boolean todos = propuestos == null || propuestos.stream().allMatch(p -> contiene(accesorios, p));
        return crearDecision(folio, todos ? "ACEPTA" : "ACEPTA PARCIAL", null);
    }

    private DecisionClienteDTO crearDecision(String folio, String tipoDecision, String observaciones) {
        return new DecisionClienteDTO(LocalDate.now(), tipoDecision, observaciones);
    }

    private boolean validarDatosRechazo(String folio, String motivo) {
        return !vacio(folio) && !vacio(motivo);
    }

    private boolean puedeRechazarse(SolicitudRentaDTO solicitud) {
        return !FORMALIZADA.equals(solicitud.getEstadoSolicitud()) && !CANCELADA.equals(solicitud.getEstadoSolicitud());
    }

    private SolicitudRentaDTO obtenerSolicitud(String folio) {
        if (folio == null) {
            return null;
        }
        for (SolicitudRentaDTO solicitud : solicitudesTemporales) {
            if (solicitud.getFolio().equalsIgnoreCase(folio.trim())) {
                return solicitud;
            }
        }
        return null;
    }

    // Un equipo que ya estaba en la solicitud suma su cantidad
    private boolean agregarEquipoSolicitado(String folio, EquipoSolicitadoDTO equipo) {
        SolicitudRentaDTO solicitud = obtenerSolicitud(folio);
        if (solicitud == null || equipo == null || vacio(equipo.getDescripcionEquipo())) {
            return false;
        }
        int cantidad = equipo.getCantidad() == null ? 1 : equipo.getCantidad();
        for (EquipoSolicitadoDTO ya : solicitud.getEquiposSolicitados()) {
            if (Objects.equals(ya.getDescripcionEquipo(), equipo.getDescripcionEquipo())) {
                ya.setCantidad((ya.getCantidad() == null ? 1 : ya.getCantidad()) + cantidad);
                return actualizarSolicitudTemporal(solicitud);
            }
        }
        solicitud.getEquiposSolicitados().add(new EquipoSolicitadoDTO(equipo.getDescripcionEquipo(), cantidad));
        return actualizarSolicitudTemporal(solicitud);
    }

    private boolean actualizarSolicitudTemporal(SolicitudRentaDTO solicitud) {
        return guardarTemporal(solicitud);
    }

    private String generarFolio() {
        String folio;
        do {
            folio = "FOL-" + siguienteFolio++;
        } while (obtenerSolicitud(folio) != null);
        return folio;
    }

    private boolean guardarTemporal(SolicitudRentaDTO solicitud) {
        quitarTemporal(solicitud.getFolio());
        return solicitudesTemporales.add(copiar(solicitud));
    }

    private boolean quitarTemporal(String folio) {
        SolicitudRentaDTO temporal = obtenerSolicitud(folio);
        return temporal != null && solicitudesTemporales.remove(temporal);
    }

    private boolean asignarPropuesta(SolicitudRentaDTO solicitud, EquipoDTO equipo, List<AccesorioDTO> accesorios) {
        solicitud.setEquipoPropuesto(equipo);
        solicitud.setAccesoriosPropuestos(accesorios == null ? new ArrayList<>() : new ArrayList<>(accesorios));
        return true;
    }

    private boolean asignarRequisitos(SolicitudRentaDTO solicitud, List<RequisitoRentaDTO> requisitos) {
        solicitud.setRequisitos(new ArrayList<>(requisitos));
        SolicitudRentaDTO temporal = obtenerSolicitud(solicitud.getFolio());
        if (temporal != null) {
            temporal.setRequisitos(new ArrayList<>(requisitos));
        }
        return true;
    }

    private boolean asignarAceptacion(SolicitudRentaDTO solicitud, UnidadFisicaDTO unidad, List<AccesorioDTO> accesorios) {
        solicitud.setUnidad(unidad);
        solicitud.setAccesoriosAceptados(new ArrayList<>(accesorios));
        return true;
    }

    private boolean cambiarEstadoTemporal(String folio, String estado) {
        SolicitudRentaDTO solicitud = obtenerSolicitud(folio);
        if (solicitud == null || vacio(estado)) {
            return false;
        }
        solicitud.setEstadoSolicitud(estado);
        return true;
    }

    private boolean contiene(List<AccesorioDTO> lista, AccesorioDTO buscado) {
        if (lista == null || buscado == null) {
            return false;
        }
        for (AccesorioDTO accesorio : lista) {
            if (accesorio != null && Objects.equals(accesorio.getIdAccesorio(), buscado.getIdAccesorio())) {
                return true;
            }
        }
        return false;
    }

    private boolean vacio(String texto) {
        return texto == null || texto.isBlank();
    }

    // La lista temporal guarda su propia copia: la presentación no la cambia por fuera
    private SolicitudRentaDTO copiar(SolicitudRentaDTO s) {
        SolicitudRentaDTO copia = new SolicitudRentaDTO(s.getIdSolicitud(), s.getFolio(), s.getFechaSolicitud(), s.getNombreObra(),
                s.getDireccionObra(), s.getDescripcionActividad(), s.getCondicionesEspeciales(), s.getEstadoSolicitud(),
                s.getCliente(), s.getPeriodo() == null ? null : new PeriodoSolicitadoDTO(s.getPeriodo().getFechaInicio(),
                        s.getPeriodo().getFechaFin(), s.getPeriodo().getDiasRenta()),
                new ArrayList<>(), lista(s.getRequerimientos()), lista(s.getRequisitos()), s.getEquipoPropuesto(),
                lista(s.getAccesoriosPropuestos()), s.getUnidad(), lista(s.getAccesoriosAceptados()));
        if (s.getEquiposSolicitados() != null) {
            for (EquipoSolicitadoDTO equipo : s.getEquiposSolicitados()) {
                copia.getEquiposSolicitados().add(new EquipoSolicitadoDTO(equipo.getDescripcionEquipo(), equipo.getCantidad()));
            }
        }
        return copia;
    }

    private <T> List<T> lista(List<T> original) {
        return original == null ? new ArrayList<>() : new ArrayList<>(original);
    }
}
