package presentacion.control;

import Excepciones.NegocioException;
import Subsistema.GestorEvaluacion;
import Subsistema.IEvaluacionTecnica;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import objetosdto.AccesorioDTO;
import objetosdto.EquipoDTO;
import objetosdto.EvaluacionTecnicaDTO;
import objetosdto.SolicitudRentaDTO;
import presentacion.mensajes.Mensaje;

public class ControlEvaluacion {
    private final ICoordinadorAplicacion coordinador;
    private IEvaluacionTecnica gestor;
    private SolicitudRentaDTO solicitud;
    private Map<EquipoDTO, String> comparacion;
    private EquipoDTO pedido;

    public ControlEvaluacion(ICoordinadorAplicacion coordinador) {
        this.coordinador = coordinador;
    }

    public void iniciar(SolicitudRentaDTO solicitud, Map<EquipoDTO, String> resultado, EquipoDTO pedido) throws NegocioException {
        var nueva = new GestorEvaluacion(List.copyOf(resultado.keySet()), solicitud);
        nueva.validarCaptura();
        this.solicitud = solicitud;
        this.gestor = nueva;
        this.pedido = pedido;
        this.comparacion = resultado;
    }

    public void seleccionar(EvaluacionTecnicaDTO seleccion) {
        try {
            String folio = solicitud.getFolio();
            var recomendado = seleccion.getRecomendado();
            var alternativo = seleccion.getAlternativo();
            var compatibles = gestor.buscarEquipoCompatibles(solicitud.getRequerimientos()).stream().map(EquipoDTO::getIdEquipo).toList();
            if (recomendado == null || !compatibles.contains(recomendado.getIdEquipo())
                    || alternativo != null && !compatibles.contains(alternativo.getIdEquipo())) {
                coordinador.mostrarAviso(Mensaje.SIN_EQUIPO_COMPATIBLE);
                return;
            }
            if (alternativo != null && Objects.equals(recomendado.getIdEquipo(), alternativo.getIdEquipo())) {
                coordinador.mostrarAviso(Mensaje.EQUIPOS_IGUALES);
                return;
            }
            gestor.agregarEquipoEvaluacion(folio, recomendado, true);
            gestor.agregarEquipoEvaluacion(folio, alternativo, false);
            var evaluacion = solicitud.getEquiposSolicitados().get(0).getEvaluacion();
            evaluacion.setMotivoIncumplimiento(motivoPedido());
            coordinador.mostrarSeleccionAccesorios(solicitud, gestor.obtenerAccesoriosDisponibles(folio).get(0).getAccesorios());
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
        }
    }

    public void registrarAccesorios(List<AccesorioDTO> elegidos) {
        try {
            if (gestor.registrarSeleccionAccesorios(solicitud.getFolio(), elegidos)) {
                coordinador.mostrarEvaluacionTecnica(solicitud);
            } else {
                coordinador.mostrarAviso(Mensaje.ERROR_REGISTRAR_ACCESORIOS);
            }
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
        }
    }

    public void enviarAInventario(IContratacionRenta contratacion) {
        try {
            gestor.terminarEvaluacion(solicitud.getFolio());
            contratacion.pasarDatosVerificacionInventario(solicitud);
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
        }
    }

    public void sinEquipoCompatible() {
        if (comparacion.containsValue(null) && !coordinador.confirmar(Mensaje.CONFIRMAR_NINGUNO_CUMPLE)) return;
        if (solicitud.getEquiposSolicitados() == null || solicitud.getEquiposSolicitados().isEmpty()) {
            coordinador.mostrarAviso(Mensaje.FALTA_EQUIPO_SOLICITUD);
            return;
        }
        String motivos = comparacion.entrySet().stream().filter(e -> e.getValue() != null)
                .map(e -> e.getKey().getModelo() + ": " + e.getValue()).collect(Collectors.joining("\n"));
        solicitud.getEquiposSolicitados().get(0).setEvaluacion(new EvaluacionTecnicaDTO(
                "Sin equipo compatible", motivos, LocalDate.now(), null, null));
        coordinador.mostrarSinEquipoCompatible(solicitud);
    }

    private String motivoPedido() {
        if (pedido == null) return null;
        for (var dato : comparacion.entrySet()) {
            if (Objects.equals(dato.getKey().getIdEquipo(), pedido.getIdEquipo()) && dato.getValue() != null) {
                return pedido.getModelo() + ": " + dato.getValue();
            }
        }
        return null;
    }
}
