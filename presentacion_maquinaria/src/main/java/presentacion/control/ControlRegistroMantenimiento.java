package presentacion.control;

import DTO_negocio.CondicionOperativaDTO;
import DTO_negocio.DetalleDanioDTO;
import DTO_negocio.MantenimientoDTO;
import DTO_negocio.ResultadoSeleccionDTO;
import DTO_negocio.TrabajoMantenimientoDTO;
import DTO_negocio.UnidadFisicaDTO;
import subsistemaRegistroMantenimiento.ISubsistemaRegistroMantenimiento;
import subsistemaRegistroMantenimiento.NegocioException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import presentacion.mensajes.Mensaje;

/**
 * Control de aplicación del CU-02: recibe lo que pide cada vista, valida con el validador, le pide al subsistema y le
 * dice al coordinador qué mostrar. Recuerda la unidad elegida y el mantenimiento abierto.
 */
public class ControlRegistroMantenimiento {

    private final ISubsistemaRegistroMantenimiento subsistema;
    private ICoordinadorAplicacion coordinador;
    private Long idUnidad;
    private MantenimientoDTO mantenimiento;

    public ControlRegistroMantenimiento(ISubsistemaRegistroMantenimiento subsistema) {
        this.subsistema = subsistema;
    }

    public void setCoordinador(ICoordinadorAplicacion coordinador) {
        this.coordinador = coordinador;
    }

    public void iniciarRegistroMantenimiento() {
        idUnidad = null;
        mantenimiento = null;
        coordinador.mostrarBusquedaUnidad();
    }

    public void buscarUnidades(String estado, String nombreEquipo) {
        List<UnidadFisicaDTO> unidades = subsistema.buscarUnidades(estado, nombreEquipo);
        coordinador.mostrarUnidadesMantenimiento(unidades);
    }

    public void seleccionarUnidad(Long idUnidad) {
        if (!ValidadorPresentacion.seleccionValida(idUnidad)) {
            coordinador.mostrarAviso(Mensaje.UNIDAD_SIN_ELEGIR);
            return;
        }
        ResultadoSeleccionDTO resultado = subsistema.seleccionarUnidad(idUnidad);
        if (!resultado.getAceptada()) {
            coordinador.mostrarAviso(Mensaje.UNIDAD_OCUPADA, resultado.getMotivo());
            return;
        }
        if (!Objects.equals(this.idUnidad, idUnidad)) {
            mantenimiento = null;
        }
        this.idUnidad = idUnidad;
        coordinador.mostrarRegistroMantenimiento(resultado);
    }

    public void registrarTrabajo(String tipoMantenimiento, LocalDate fechaRealizacion) {
        if (idUnidad == null) {
            return;
        }
        if (!ValidadorPresentacion.datosMantenimientoValidos(tipoMantenimiento, fechaRealizacion)) {
            coordinador.mostrarAviso(Mensaje.FALTAN_DATOS_MANTENIMIENTO);
            return;
        }
        try {
            if (mantenimiento == null || !mantenimiento.getTipoMantenimiento().equals(tipoMantenimiento)
                    || !mantenimiento.getFechaRealizacion().equals(fechaRealizacion)) {
                mantenimiento = subsistema.abrirMantenimiento(new MantenimientoDTO(null, idUnidad, tipoMantenimiento,
                        fechaRealizacion, "", new ArrayList<>(), null, null, null));
            }
            List<DetalleDanioDTO> porAtender = subsistema.consultarDanosPorAtender(idUnidad);
            coordinador.mostrarTrabajoRealizado(porAtender);
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.MANTENIMIENTO_NO_ABIERTO, ex.getMessage());
        }
    }

    public void guardarTrabajo(Long idDano, String trabajoRealizado, String resultado) {
        if (idUnidad == null || mantenimiento == null) {
            return;
        }
        if (!ValidadorPresentacion.datosTrabajoValidos(idDano, trabajoRealizado, resultado)) {
            coordinador.mostrarAviso(Mensaje.FALTAN_DATOS_TRABAJO);
            return;
        }
        TrabajoMantenimientoDTO trabajo = new TrabajoMantenimientoDTO(null, null, idDano, trabajoRealizado.strip(),
                resultado);
        try {
            trabajo = subsistema.guardarTrabajo(idUnidad, trabajo);
            coordinador.mostrarTrabajoGuardado(trabajo);
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.TRABAJO_NO_GUARDADO, ex.getMessage());
        }
    }

    public void continuar(String tipoMantenimiento, LocalDate fechaRealizacion) {
        if (idUnidad == null) {
            return;
        }
        if (!ValidadorPresentacion.datosMantenimientoValidos(tipoMantenimiento, fechaRealizacion)) {
            coordinador.mostrarAviso(Mensaje.FALTAN_DATOS_MANTENIMIENTO);
            return;
        }
        try {
            if (mantenimiento == null || !mantenimiento.getTipoMantenimiento().equals(tipoMantenimiento)
                    || !mantenimiento.getFechaRealizacion().equals(fechaRealizacion)) {
                mantenimiento = subsistema.abrirMantenimiento(new MantenimientoDTO(null, idUnidad, tipoMantenimiento,
                        fechaRealizacion, "", new ArrayList<>(), null, null, null));
            }
            CondicionOperativaDTO condicion = subsistema.obtenerCondicionOperativa(idUnidad);
            coordinador.mostrarCondicionOperativa(condicion);
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.MANTENIMIENTO_NO_ABIERTO, ex.getMessage());
        }
    }

    public void registrarMantenimiento(String nuevoEstado, String observaciones) {
        if (idUnidad == null || mantenimiento == null) {
            return;
        }
        if (!ValidadorPresentacion.estadoUnidadValido(nuevoEstado)) {
            coordinador.mostrarAviso(Mensaje.FALTA_NUEVO_ESTADO);
            return;
        }
        mantenimiento.setObservaciones(observaciones == null ? "" : observaciones.strip());
        try {
            MantenimientoDTO guardado = subsistema.registrarMantenimiento(mantenimiento, nuevoEstado);
            idUnidad = null;
            mantenimiento = null;
            coordinador.mostrarMantenimientoRegistrado(guardado);
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.MANTENIMIENTO_NO_REGISTRADO, ex.getMessage());
        }
    }

    public void regresarARegistro() {
        coordinador.volverARegistroMantenimiento();
    }

    public void regresarABusqueda() {
        coordinador.mostrarBusquedaUnidad();
    }

    public void terminar() {
        idUnidad = null;
        mantenimiento = null;
        coordinador.mostrarMenuPrincipal();
    }
}
