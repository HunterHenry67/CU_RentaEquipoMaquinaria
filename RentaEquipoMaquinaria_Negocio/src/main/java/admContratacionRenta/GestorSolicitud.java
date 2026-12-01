/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package admContratacionRenta;

import objetosNegocio.BO.IEquipoBO;
import objetosNegocio.BO.ISolicitudRentaBO;
import Excepciones.NegocioException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import DTO_negocio.AccesorioDTO;
import DTO_negocio.CancelacionSolicitudDTO;
import DTO_negocio.EquipoDTO;
import DTO_negocio.EquipoSolicitadoDTO;
import DTO_negocio.RequisitoRentaDTO;
import DTO_negocio.ResultadoCancelacionDTO;
import DTO_negocio.SolicitudRentaDTO;

/**
 *
 * @author BALAMRUSH
 */
public class GestorSolicitud {

    private static final String ESTADO_CANCELADA = "Cancelada";

    private ISolicitudRentaBO solicitudBO;
    private IEquipoBO equipoBO;
    private final  Map<String, SolicitudRentaDTO> temporal = new HashMap<>();
    private int inicioFolio = 89241;
    
    public GestorSolicitud(ISolicitudRentaBO solicitudBO, IEquipoBO equipoBO) {
        this.solicitudBO = solicitudBO;
        this.equipoBO = equipoBO;
    }

    public SolicitudRentaDTO registrar(SolicitudRentaDTO solicitud) throws NegocioException{
        boolean solicitudCommpleto = solicitud != null && solicitud.getCliente() != null && solicitud.getPeriodo() != null && solicitud.getNombreObra() != null
                && !solicitud.getNombreObra().isBlank() && solicitud.getDireccionObra() != null && !solicitud.getDireccionObra().isBlank()
                && solicitud.getDescripcionActividad() != null && !solicitud.getDescripcionActividad().isBlank();
        
        boolean validarPeriodo = solicitudCommpleto && solicitud.getPeriodo().getFechaInicio() != null && solicitud.getPeriodo().getFechaFin() != null
                && !solicitud.getPeriodo().getFechaFin().isBefore(solicitud.getPeriodo().getFechaInicio());
        if(!solicitudCommpleto || !validarPeriodo){
            throw new NegocioException("Datos incompletos o inválidos.");
        }
        solicitud.getPeriodo().setDiasRenta(solicitud.getPeriodo().calcularDiasRenta());
        asignarFolio(solicitud);
        temporal.put(solicitud.getFolio(), solicitud);
        return solicitud;
    }

    
    public SolicitudRentaDTO buscarPorId(String folio) throws NegocioException {
        if (folio == null || folio.isBlank()) {
            throw new NegocioException("El folio que se encuentra buscando no existe.");
        }
        String folioNormalizado = folio.trim().toUpperCase(Locale.ROOT);
        SolicitudRentaDTO solicitud = temporal.get(folioNormalizado);
        return solicitud != null ? solicitud : solicitudBO.buscarPorFolio(folioNormalizado);
    }

    public synchronized void guardarSolicitudFormalizada(SolicitudRentaDTO solicitud) {
        SolicitudRentaDTO guardada = solicitudBO.buscarPorFolio(solicitud.getFolio());
        if (guardada == null) {
            solicitud.setIdSolicitud(solicitudBO.registrarSolicitud(solicitud).getIdSolicitud());
            return;
        }
        solicitud.setIdSolicitud(guardada.getIdSolicitud());
        solicitudBO.actualizar(solicitud);
    }
    

    public boolean agregarEquipo(String folio, EquipoSolicitadoDTO equipo) throws NegocioException {
        SolicitudRentaDTO solicitud = temporal.get(folio);

        if (solicitud == null) {
            throw new NegocioException("La solcitud no existe.");
        }
        if(solicitud.getEquiposSolicitados() == null){
            solicitud.setEquiposSolicitados(new ArrayList<>());
        }
        solicitud.getEquiposSolicitados().add(equipo);
        return true;
    }

    public boolean asignarAccesorio(String folio, List<AccesorioDTO> accesorios) throws NegocioException {
        SolicitudRentaDTO solicitud = buscarPorId(folio);
        if (solicitud == null || solicitud.getEquiposSolicitados() == null || solicitud.getEquiposSolicitados().isEmpty()) {
            throw new NegocioException("");
        }
        EquipoSolicitadoDTO solicitado = solicitud.getEquiposSolicitados().get(0);
        if (solicitado == null || solicitado.getEvaluacion() == null || solicitado.getEvaluacion().getRecomendado() == null) {
            throw new NegocioException("");
        }
        EquipoDTO recomendado = solicitado.getEvaluacion().getRecomendado();

        EquipoDTO equipoCatalogo = equipoBO.buscarEquipoPorId(recomendado.getIdEquipo());

        if (equipoCatalogo == null) {
            throw new NegocioException("");
        }

        List<AccesorioDTO> asignados = new ArrayList<>();
        if (accesorios != null) {
            for (AccesorioDTO accesorio : accesorios) {
                if (accesorio != null && !asignados.contains(accesorio)) {
                    asignados.add(accesorio);
                }
            }
        }
        recomendado.setAccesorios(asignados);
        solicitudBO.actualizar(solicitud);
        return true;
    }

    public boolean actualizarEstado(String folio, String estado) throws NegocioException {
        obtenerPorFolio(folio);
        if (estado == null || estado.isBlank()) {
            return false;
        }
        return cambiarEstadoTemporal(folio, estado.trim());
    }
    
    public ResultadoCancelacionDTO cancelar(String folio, String motivo) throws NegocioException {
        if (folio == null || folio.isBlank() || motivo == null || motivo.isBlank()) {
            throw new NegocioException("El folio y el motivo son obligatorios.");
        }
        SolicitudRentaDTO solicitud = buscarPorId(folio);
        if (solicitud == null) {
            throw new NegocioException("La solicitud que se quiere cancelar no existe.");
        }
        String estado = solicitud.getEstadoSolicitud();
        if ("Formalizada".equalsIgnoreCase(estado) || ESTADO_CANCELADA.equalsIgnoreCase(estado)
                || "Rechazada".equalsIgnoreCase(estado)) {
            throw new NegocioException("La solicitud ya no se puede cancelar.");
        }
        return registrarCancelacion(solicitud, motivo);
    }

    public ResultadoCancelacionDTO cancelarBorrador(SolicitudRentaDTO solicitud) throws NegocioException {
        if (solicitud == null || solicitud.getCliente() == null
                || solicitud.getMotivoCancelacion() == null || solicitud.getMotivoCancelacion().isBlank()) {
            throw new NegocioException("Se requiere el cliente y el motivo para cancelar la solicitud.");
        }
        asignarFolio(solicitud);
        solicitud.setFechaSolicitud(LocalDate.now());
        return registrarCancelacion(solicitud, solicitud.getMotivoCancelacion());
    }

    private void asignarFolio(SolicitudRentaDTO solicitud) {
        solicitud.setFolio("FOL-" + inicioFolio++);
    }

    private ResultadoCancelacionDTO registrarCancelacion(SolicitudRentaDTO solicitud, String motivo) throws NegocioException {
        String estadoAnterior = solicitud.getEstadoSolicitud();
        String motivoAnterior = solicitud.getMotivoCancelacion();
        solicitud.setEstadoSolicitud(ESTADO_CANCELADA);
        solicitud.setMotivoCancelacion(motivo.trim());

        if (!guardarCancelacion(solicitud)) {
            solicitud.setEstadoSolicitud(estadoAnterior);
            solicitud.setMotivoCancelacion(motivoAnterior);
            throw new NegocioException("No fue posible guardar la cancelación.");
        }
        temporal.remove(solicitud.getFolio());
        return new ResultadoCancelacionDTO(true, ESTADO_CANCELADA, "La solicitud se canceló correctamente");
    }

    private boolean guardarCancelacion(SolicitudRentaDTO solicitud) {
        SolicitudRentaDTO registrada = solicitudBO.buscarPorFolio(solicitud.getFolio());
        if (registrada != null) {
            solicitud.setIdSolicitud(registrada.getIdSolicitud());
            solicitudBO.actualizar(solicitud);
            return true;
        }

        CancelacionSolicitudDTO cancelacionSolicitud = new CancelacionSolicitudDTO();
        cancelacionSolicitud.setFolio(solicitud.getFolio());
        cancelacionSolicitud.setMotivo(solicitud.getMotivoCancelacion());
        cancelacionSolicitud.setFechaCancelacion(LocalDate.now());
        cancelacionSolicitud.setSolicitud(solicitud);
        return solicitudBO.cancelarSolicitud(cancelacionSolicitud);
    }

    public SolicitudRentaDTO obtenerPorFolio(String folio) throws NegocioException {
        SolicitudRentaDTO solicitud = obtenerSolicitud(folio);
        if (solicitud == null) {
            throw new NegocioException("La solicitud no existe.");
        }
        return solicitud;
    }

    private SolicitudRentaDTO obtenerSolicitud(String folio) {
        if (folio == null || folio.isBlank()) {
            return null;
        }
        return temporal.get(folio.trim());
    }

    public boolean puedeCotizarse(SolicitudRentaDTO solicitud) {
        if (solicitud == null) {
            return false;
        }
        String estado = solicitud.getEstadoSolicitud();
        if (estado != null && (estado.equalsIgnoreCase("Formalizada") || estado.equalsIgnoreCase("Cancelada") || estado.equalsIgnoreCase("Rechazada"))) {
            return false;
        }
        List<EquipoSolicitadoDTO> equipos = solicitud.getEquiposSolicitados();
        return equipos != null && !equipos.isEmpty() && equipos.get(0) != null && equipos.get(0).getEvaluacion() != null
                && equipos.get(0).getEvaluacion().getRecomendado() != null;
    }

    public boolean puedeVerificarRequisitos(SolicitudRentaDTO solicitud) {
        if (solicitud == null) {
            return false;
        }
        String estado = solicitud.getEstadoSolicitud();
        return "COTIZADA".equalsIgnoreCase(estado) || "REQUISITOS PENDIENTES".equalsIgnoreCase(estado)
                || "REQUISITOS CUMPLIDOS".equalsIgnoreCase(estado);
    }

    public boolean registrarRequisitos(SolicitudRentaDTO solicitud, List<RequisitoRentaDTO> requisitos) throws NegocioException {
        if (solicitud == null || requisitos == null) {
            throw new NegocioException("Los requisitos de la renta no son válidos.");
        }
        List<RequisitoRentaDTO> aplican = determinarRequisitos(solicitud);
        boolean cumple = cumpleRequisitos(requisitos, aplican);
        asignarRequisitos(solicitud, requisitos);
        cambiarEstadoTemporal(solicitud.getFolio(), cumple ? "REQUISITOS CUMPLIDOS" : "REQUISITOS PENDIENTES");
        return cumple;
    }

    public List<RequisitoRentaDTO> determinarRequisitos(SolicitudRentaDTO solicitud) {
        List<RequisitoRentaDTO> aplican = new ArrayList<>();
        if (solicitud == null || solicitud.getRequisitos() == null) {
            return aplican;
        }
        for (RequisitoRentaDTO requisito : solicitud.getRequisitos()) {
            if (requisito != null && !"No requerido".equalsIgnoreCase(requisito.getEstadoRequisito())) {
                aplican.add(requisito);
            }
        }
        return aplican;
    }

    public boolean cumpleRequisitos(List<RequisitoRentaDTO> requisitos, List<RequisitoRentaDTO> aplican) {
        if (requisitos == null || aplican == null) {
            return false;
        }
        for (RequisitoRentaDTO aplica : aplican) {
            if (!Boolean.TRUE.equals(aplica.getEsObligatorio())) {
                continue;
            }
            RequisitoRentaDTO capturado = null;
            for (RequisitoRentaDTO requisito : requisitos) {
                if (requisito != null && requisito.getDescripcion() != null && requisito.getDescripcion().equalsIgnoreCase(aplica.getDescripcion())) {
                    capturado = requisito;
                }
            }
            if (capturado == null || "Pendiente".equalsIgnoreCase(capturado.getEstadoRequisito())) {
                return false;
            }
        }
        return true;
    }

    public boolean asignarRequisitos(SolicitudRentaDTO solicitud, List<RequisitoRentaDTO> requisitos) {
        if (solicitud == null || requisitos == null) {
            return false;
        }
        solicitud.setRequisitos(new ArrayList<>(requisitos));
        return true;
    }

    public boolean cambiarEstadoTemporal(String folio, String estado) {
        SolicitudRentaDTO solicitud = obtenerSolicitud(folio);
        if (solicitud == null || estado == null || estado.isBlank()) {
            return false;
        }
        solicitud.setEstadoSolicitud(estado);
        return true;
    }
}
