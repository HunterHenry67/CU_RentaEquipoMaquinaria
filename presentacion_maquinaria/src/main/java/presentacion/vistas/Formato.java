package presentacion.vistas;

import java.time.format.DateTimeFormatter;
import DTO_negocio.EquipoDTO;
import DTO_negocio.PeriodoSolicitadoDTO;
import DTO_negocio.SolicitudRentaDTO;

/**
 * Textos que varias pantallas muestran igual a partir de la solicitud que les pasa el
 * Coordinador de Aplicación. Solo da formato: no decide nada del flujo ni del negocio.
 */
public class Formato {

    private Formato() {
    }

    public static String texto(String valor) {
        return valor == null ? "" : valor;
    }

    public static String nombreCliente(SolicitudRentaDTO solicitud) {
        return solicitud.getCliente() == null ? "" : texto(solicitud.getCliente().getNombre());
    }

    // "10/09/2026 al 15/09/2026 · 6 días"
    public static String periodo(SolicitudRentaDTO solicitud) {
        PeriodoSolicitadoDTO periodo = solicitud.getPeriodo();
        if (periodo == null || periodo.getFechaInicio() == null || periodo.getFechaFin() == null) {
            return "";
        }
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return periodo.getFechaInicio().format(formato) + " al " + periodo.getFechaFin().format(formato) + (periodo.getDiasRenta() == null ? "" : " · " + periodo.getDiasRenta() + " días");
    }

    // El equipo que se le propone al cliente (el recomendado de la evaluación)
    public static EquipoDTO equipoRecomendado(SolicitudRentaDTO solicitud) {
        return solicitud == null ? null : solicitud.getEquipoPropuesto();
    }
}
