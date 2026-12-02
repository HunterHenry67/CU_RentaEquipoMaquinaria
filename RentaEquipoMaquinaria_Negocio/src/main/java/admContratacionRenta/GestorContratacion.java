/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package admContratacionRenta;

import DTO_infraestructura.CorreoDTO;
import DTO_negocio.ClienteDTO;
import DTO_negocio.ContratacionRentaDTO;
import DTO_negocio.DecisionClienteDTO;
import DTO_negocio.EquipoDTO;
import DTO_negocio.OrdenEntregaDTO;
import DTO_negocio.SolicitudRentaDTO;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import objetosNegocio.BO.IContratacionRentaBO;
import objetosNegocio.BO.IDecisionClienteBO;
import objetosNegocio.BO.IOrdenEntregaBO;
import servicioCorreo.IServicioCorreo;

/**
 * Decisión del cliente, contratación y orden de entrega. Al registrar la orden se le avisa al cliente por correo.
 */
class GestorContratacion {

    static final String HORARIO_ENTREGA = "antes de las 8:00 AM";
    private static final String FORMALIZADA = "FORMALIZADA";

    private final IContratacionRentaBO contratacionRentaBO;
    private final IOrdenEntregaBO ordenEntregaBO;
    private final IDecisionClienteBO decisionClienteBO;
    private final IServicioCorreo servicioCorreo;
    private final Map<String, DecisionClienteDTO> decisionesTemporales = new LinkedHashMap<>();

    GestorContratacion(IContratacionRentaBO contratacionRentaBO, IOrdenEntregaBO ordenEntregaBO,
            IDecisionClienteBO decisionClienteBO, IServicioCorreo servicioCorreo) {
        this.contratacionRentaBO = contratacionRentaBO;
        this.ordenEntregaBO = ordenEntregaBO;
        this.decisionClienteBO = decisionClienteBO;
        this.servicioCorreo = servicioCorreo;
    }

    boolean registrarDecision(String folio, DecisionClienteDTO decision) {
        guardarDecision(folio, decision);
        return decisionClienteBO.registrarDecision(folio, decision) != null;
    }

    ContratacionRentaDTO crearContratacion(SolicitudRentaDTO solicitud) {
        return contratacionRentaBO.registrarContratacion(armarContratacion(solicitud));
    }

    boolean validarDatosEntrega(String folio, String horario) {
        return folio != null && !folio.isBlank() && horario != null && !horario.isBlank();
    }

    OrdenEntregaDTO generarOrden(ContratacionRentaDTO contratacion, String horario, String direccionEntrega) {
        if (contratacion == null || contratacion.getIdContratacion() == null) {
            return null;
        }
        String horarioEntrega = horario == null || horario.isBlank() ? HORARIO_ENTREGA : horario.trim();
        OrdenEntregaDTO orden = construirOrden(contratacion, contratacion.getFechaInicio(), horarioEntrega, direccionEntrega);
        OrdenEntregaDTO registrada = ordenEntregaBO.registrarOrden(contratacion.getIdContratacion(), orden);
        if (registrada != null) {
            contratacion.setOrdenEntrega(registrada);
        }
        return registrada;
    }

    boolean cancelarContratacion(ContratacionRentaDTO contratacion) {
        return contratacion != null && contratacionRentaBO.cancelarContratacion(contratacion.getIdContratacion());
    }

    boolean guardarDecision(String folio, DecisionClienteDTO decision) {
        if (folio == null || decision == null) {
            return false;
        }
        decisionesTemporales.put(folio.trim().toUpperCase(), decision);
        return true;
    }

    // La hoja del rechazo: queda registrada con el motivo y sin unidad apartada
    OrdenEntregaDTO generarOrdenRechazo(String folio, DecisionClienteDTO decision) {
        OrdenEntregaDTO orden = construirOrdenRechazo(decision);
        return ordenEntregaBO.registrarOrdenRechazo(folio, orden);
    }

    // Se avisa al cliente; si el servicio no responde la orden se queda registrada
    boolean enviarOrdenPorCorreo(String folio, ContratacionRentaDTO contratacion, EquipoDTO equipo) {
        ClienteDTO cliente = contratacion.getCliente();
        OrdenEntregaDTO orden = contratacion.getOrdenEntrega();
        if (cliente == null || orden == null || cliente.getCorreo() == null) {
            return false;
        }
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/uuuu");
        String cuerpo = """
                Hola, %s:

                Se registró la orden de entrega de la solicitud %s.
                Equipo: %s, unidad %s.
                Entrega: %s, %s.
                Dirección: %s.
                """.formatted(cliente.getNombre(), folio, equipo == null ? "" : equipo.getModelo(),
                contratacion.getUnidad() == null ? "" : contratacion.getUnidad().getNumeroEconomico(),
                orden.getFechaEntrega() == null ? "" : orden.getFechaEntrega().format(formato), orden.getHorario(),
                orden.getDireccionEntrega());
        return servicioCorreo.enviarCorreo(new CorreoDTO(cliente.getCorreo().trim(), "Orden de entrega " + folio, cuerpo));
    }

    // ---------------------------------------------------------------- privados
    private OrdenEntregaDTO construirOrden(ContratacionRentaDTO contratacion, LocalDate fechaEntrega, String horario, String direccionEntrega) {
        return new OrdenEntregaDTO(null, LocalDate.now(), fechaEntrega, direccionEntrega, horario, "GENERADA");
    }

    private OrdenEntregaDTO construirOrdenRechazo(DecisionClienteDTO decision) {
        return new OrdenEntregaDTO(null, LocalDate.now(), null, null, null, "RECHAZADA");
    }

    // La contratación con lo que aceptó el cliente; la tarifa y el depósito son los del equipo propuesto
    private ContratacionRentaDTO armarContratacion(SolicitudRentaDTO solicitud) {
        EquipoDTO equipo = solicitud.getEquipoPropuesto();
        ContratacionRentaDTO contratacion = new ContratacionRentaDTO();
        contratacion.setFechaFormalizacion(LocalDate.now());
        contratacion.setFechaInicio(solicitud.getPeriodo().getFechaInicio());
        contratacion.setFechaFin(solicitud.getPeriodo().getFechaFin());
        contratacion.setTarifaAcordada(equipo == null ? null : equipo.getCostoDiario());
        contratacion.setDepositoGarantia(equipo == null ? null : equipo.getDepositoGarantia());
        contratacion.setEstado(FORMALIZADA);
        contratacion.setCliente(solicitud.getCliente());
        contratacion.setUnidad(solicitud.getUnidad());
        contratacion.setAccesorios(new ArrayList<>(solicitud.getAccesoriosAceptados()));
        return contratacion;
    }

    private DecisionClienteDTO obtenerDecision(String folio) {
        return folio == null ? null : decisionesTemporales.get(folio.trim().toUpperCase());
    }
}
