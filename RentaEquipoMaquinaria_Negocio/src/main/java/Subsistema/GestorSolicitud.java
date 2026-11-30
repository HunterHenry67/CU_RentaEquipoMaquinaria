package Subsistema;

import Excepciones.NegocioException;
import Utilidades.ValidadorCliente;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.List;
import objetosdto.CancelacionSolicitudDTO;
import objetosdto.PeriodoSolicitadoDTO;
import objetosdto.RequisitoRentaDTO;
import objetosdto.ResultadoCancelacionDTO;
import objetosdto.SolicitudRentaDTO;
import objetosnegocio.bo.ISolicitudRentaBO;
import objetosnegocio.bo.SolicitudRentaBO;

/**
 * Las solicitudes de renta: su folio, su registro, su cancelación y los días del periodo.
 */
class GestorSolicitud {

    private final ISolicitudRentaBO solicitudRentaBO = SolicitudRentaBO.getInstance();

    public String generarFolio() {
        return solicitudRentaBO.siguienteFolio();
    }

    public SolicitudRentaDTO crear(SolicitudRentaDTO solicitud) {
        if (solicitud == null || solicitud.getCliente() == null || solicitud.getPeriodo() == null
                || !ValidadorCliente.camposVacios("Obra", solicitud.getNombreObra(), "Dirección", solicitud.getDireccionObra(),
                        "Actividad", solicitud.getDescripcionActividad()).isEmpty()) {
            throw new NegocioException("La solicitud tiene datos incompletos.");
        }
        PeriodoSolicitadoDTO periodo = solicitud.getPeriodo();
        if (periodo.getFechaInicio() == null || periodo.getFechaFin() == null || periodo.getFechaFin().isBefore(periodo.getFechaInicio())) {
            throw new NegocioException("El periodo de la solicitud no es válido.");
        }
        return solicitudRentaBO.guardarSolicitud(solicitud);
    }

    public SolicitudRentaDTO obtenerPorFolio(String folio) {
        SolicitudRentaDTO solicitud = solicitudRentaBO.consultarSolicitud(folio == null ? null : folio.trim().toUpperCase(Locale.ROOT));
        if (solicitud == null) {
            throw new NegocioException("No hay ninguna solicitud con el folio " + folio + ".");
        }
        return solicitud;
    }

    public void actualizar(SolicitudRentaDTO solicitud) {
        solicitudRentaBO.actualizarSolicitud(solicitud);
    }

    // También se puede cancelar la solicitud que se está capturando.
    public ResultadoCancelacionDTO cancelar(SolicitudRentaDTO solicitud) {
        if (solicitud == null || ValidadorCliente.textoVacio(solicitud.getMotivoCancelacion())) {
            return new ResultadoCancelacionDTO(false, null, "falta el motivo de cancelación");
        }
        SolicitudRentaDTO registrada = solicitudRentaBO.consultarSolicitud(solicitud.getFolio());
        String estado = registrada == null ? solicitud.getEstadoSolicitud() : registrada.getEstadoSolicitud();
        if ("Formalizada".equalsIgnoreCase(estado)) {
            return new ResultadoCancelacionDTO(false, estado, "ya tiene una contratación formalizada");
        }
        if ("Cancelada".equalsIgnoreCase(estado) || "Rechazada".equalsIgnoreCase(estado)) {
            return new ResultadoCancelacionDTO(false, estado, "la solicitud ya está cerrada");
        }
        SolicitudRentaDTO cancelada = registrada == null ? solicitud : registrada;
        if (cancelada.getCliente() == null) {
            return new ResultadoCancelacionDTO(false, estado, "la solicitud no tiene un cliente asociado");
        }
        cancelada.setEstadoSolicitud("Cancelada");
        cancelada.setMotivoCancelacion(solicitud.getMotivoCancelacion().trim());
        CancelacionSolicitudDTO cancelacion = new CancelacionSolicitudDTO();
        cancelacion.setFolio(cancelada.getFolio());
        cancelacion.setMotivo(cancelada.getMotivoCancelacion());
        cancelacion.setFechaCancelacion(LocalDate.now());
        cancelacion.setSolicitud(cancelada);
        if (!solicitudRentaBO.cancelarSolicitud(cancelacion)) {
            return new ResultadoCancelacionDTO(false, estado, "no se pudo guardar la cancelación");
        }
        return new ResultadoCancelacionDTO(true, "Cancelada", null);
    }

    public List<RequisitoRentaDTO> listarRequisitos() {
        return solicitudRentaBO.consultarRequisitos();
    }

    // Se cobra también el día en que termina la renta: del 10 al 15 son 6 días
    public int diasRenta(PeriodoSolicitadoDTO periodo) {
        return (int) ChronoUnit.DAYS.between(periodo.getFechaInicio(), periodo.getFechaFin()) + 1;
    }
}
