/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentacion.control;

import DTO_negocio.EquipoDTO;
import java.util.List;
import admProgramarMantenimientoPreventivo.IAdminProgramarMantenimientoPreventivo;
import DTO_negocio.UnidadFisicaDTO;
import DTO_negocio.MantenimientoPreventivoDTO;
import presentacion.mensajes.Mensaje;
import java.time.LocalDate;
import Excepciones_PMP.NegocioException;

/**
 *
 * @author alexg
 */
public class ProgramarMantenimientoPreventivo implements IProgramarMantenimientoPreventivo {

    private ICoordinadorAplicacion coordinador;
    private final IAdminProgramarMantenimientoPreventivo subsistema;
    private Long idUnidadSeleccionada;
    private Long idEquipoSeleccionado;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String motivo;
    private EquipoDTO equipoSeleccionado;
    private UnidadFisicaDTO unidadSeleccionada;

    public ProgramarMantenimientoPreventivo(IAdminProgramarMantenimientoPreventivo subsistema) {

        this.subsistema = subsistema;
    }

    public void setCoordinador(ICoordinadorAplicacion coordinador) {
        this.coordinador = coordinador;
    }

    @Override
    public void abrirMenuPrincipal() {
        coordinador.mostrarMenuPrincipal();
    }

    @Override
    public void abrirSeleccionUnidad() {
        List<EquipoDTO> equipos = subsistema.consultarEquipos();

        coordinador.mostrarSeleccionUnidad(equipos);
    }

    @Override
    public void abrirSeleccionPeriodo() {

        List<EquipoDTO> equipos = subsistema.consultarEquipos();

        List<UnidadFisicaDTO> unidades = subsistema.consultarUnidades(idEquipoSeleccionado);

        this.equipoSeleccionado = null;
        this.unidadSeleccionada = null;

        for (EquipoDTO equipo : equipos) {

            if (equipo.getIdEquipo().equals(idEquipoSeleccionado)) {
                equipoSeleccionado = equipo;
                break;
            }
        }

        for (UnidadFisicaDTO unidad : unidades) {

            if (unidad.getIdUnidad().equals(idUnidadSeleccionada)) {
                unidadSeleccionada = unidad;
                break;
            }
        }

        coordinador.mostrarSeleccionPeriodo(equipoSeleccionado, unidadSeleccionada);
    }

    @Override
    public void abrirResumenMantenimiento() {

        coordinador.mostrarResumenMantenimiento(equipoSeleccionado, unidadSeleccionada, fechaInicio, fechaFin);
    }

    @Override
    public void seleccionarEquipo(Long idEquipo) {

        if (!ValidadorPresentacion.seleccionValida(idEquipo)) {

            coordinador.mostrarAviso(Mensaje.MANTENIMIENTO_EQUIPO_SIN_SELECCIONAR);

            return;
        }

        List<UnidadFisicaDTO> unidades = subsistema.consultarUnidades(idEquipo);

        coordinador.mostrarUnidades(unidades);
    }

    @Override
    public void seleccionarUnidad(Long idUnidad) {

        MantenimientoPreventivoDTO mantenimiento = subsistema.consultarMantenimientoAnterior(idUnidad);

        coordinador.mostrarMantenimientoAnterior(mantenimiento);
    }

    @Override
    public void confirmarSeleccionUnidad(Long idEquipo, Long idUnidad) {

        if (!ValidadorPresentacion.seleccionValida(idEquipo)) {

            coordinador.mostrarAviso(Mensaje.MANTENIMIENTO_EQUIPO_SIN_SELECCIONAR);

            return;
        }

        if (!ValidadorPresentacion.seleccionValida(idUnidad)) {

            coordinador.mostrarAviso(Mensaje.MANTENIMIENTO_UNIDAD_SIN_SELECCIONAR);

            return;
        }

        List<UnidadFisicaDTO> unidades = subsistema.consultarUnidades(idEquipo);

        UnidadFisicaDTO unidadSeleccionada = null;

        for (UnidadFisicaDTO unidad : unidades) {

            if (unidad.getIdUnidad().equals(idUnidad)) {

                unidadSeleccionada = unidad;
                break;
            }
        }

        if (unidadSeleccionada == null) {

            coordinador.mostrarAviso(Mensaje.MANTENIMIENTO_UNIDAD_NO_DISPONIBLE);

            return;
        }

        String estado = subsistema.verificarDisponibilidad(idUnidad);

        String numeroEconomico = unidadSeleccionada.getNumeroEconomico();

        if ("Ocupada".equals(estado)) {

            coordinador.mostrarUnidadOcupada(numeroEconomico);

            return;
        }

        if ("En Mantenimiento".equals(estado)) {

            coordinador.mostrarUnidadEnMantenimiento(numeroEconomico);

            return;
        }

        if (!"Disponible".equals(estado)) {

            coordinador.mostrarAviso(Mensaje.MANTENIMIENTO_UNIDAD_NO_DISPONIBLE);

            return;
        }

        this.idEquipoSeleccionado = idEquipo;
        this.idUnidadSeleccionada = idUnidad;

        abrirSeleccionPeriodo();
    }

    @Override
    public void seleccionarPeriodo(LocalDate fechaInicio, LocalDate fechaFin, String motivo) {

        if (!ValidadorPresentacion.fechaValida(fechaInicio) || !ValidadorPresentacion.fechaValida(fechaFin)) {

            coordinador.mostrarAviso(Mensaje.MANTENIMIENTO_FALTAN_FECHAS);

            return;
        }

        if (!ValidadorPresentacion.esPeriodoValido(fechaInicio, fechaFin)) {

            coordinador.mostrarAviso(Mensaje.MANTENIMIENTO_FECHAS_INVALIDAS);

            return;
        }

        if (fechaInicio.isBefore(LocalDate.now())) {

            coordinador.mostrarAviso(Mensaje.MANTENIMIENTO_FECHA_PASADA);

            return;
        }

        if (ValidadorPresentacion.textoVacio(motivo)) {

            coordinador.mostrarAviso(Mensaje.MANTENIMIENTO_FALTA_MOTIVO);

            return;
        }

        try {

            subsistema.validarPeriodo(idUnidadSeleccionada, fechaInicio, fechaFin);

            this.fechaInicio = fechaInicio;
            this.fechaFin = fechaFin;
            this.motivo = motivo.trim();

            abrirResumenMantenimiento();

        } catch (NegocioException ex) {

            coordinador.mostrarAviso(Mensaje.ERROR_ProgramarMantenimientoPreventivo_Negocio, ex.getMessage());
        }
    }

    @Override
    public void regresarSeleccionUnidad() {

        coordinador.mostrarSeleccionUnidad();
    }

    @Override
    public void regresarSeleccionPeriodo() {

        coordinador.mostrarSeleccionPeriodo();
    }

    @Override
    public void asignarMantenimiento() {

        MantenimientoPreventivoDTO mantenimiento = new MantenimientoPreventivoDTO();

        mantenimiento.setIdUnidad(idUnidadSeleccionada);
        mantenimiento.setFechaInicio(fechaInicio);
        mantenimiento.setFechaFin(fechaFin);
        mantenimiento.setMotivo(motivo);

        try {

            subsistema.asignarMantenimiento(mantenimiento);

            coordinador.mostrarMensaje(Mensaje.MANTENIMIENTO_REGISTRADO);

            abrirMenuPrincipal();

        } catch (NegocioException ex) {

            coordinador.mostrarAviso(Mensaje.ERROR_ProgramarMantenimientoPreventivo_Negocio, ex.getMessage());
        }
    }

    @Override
    public void abrirCalendarioMantenimiento(Long idEquipo, Long idUnidad) {

        if (!ValidadorPresentacion.seleccionValida(idEquipo)) {

            coordinador.mostrarAviso(Mensaje.MANTENIMIENTO_EQUIPO_SIN_SELECCIONAR);

            return;
        }

        if (!ValidadorPresentacion.seleccionValida(idUnidad)) {

            coordinador.mostrarAviso(Mensaje.MANTENIMIENTO_UNIDAD_SIN_SELECCIONAR);

            return;
        }

        EquipoDTO equipo = null;

        UnidadFisicaDTO unidad = null;

        for (EquipoDTO e : subsistema.consultarEquipos()) {

            if (idEquipo.equals(e.getIdEquipo())) {

                equipo = e;

                break;
            }
        }

        for (UnidadFisicaDTO u : subsistema.consultarUnidades(idEquipo)) {

            if (idUnidad.equals(u.getIdUnidad())) {

                unidad = u;

                break;
            }
        }

        if (equipo == null || unidad == null) {

            coordinador.mostrarAviso(Mensaje.MANTENIMIENTO_UNIDAD_NO_DISPONIBLE);

            return;
        }

        List<MantenimientoPreventivoDTO> mantenimientos = subsistema.consultarMantenimientos(idUnidad);

        coordinador.mostrarCalendarioMantenimiento(equipo, unidad, mantenimientos);
    }

    @Override
    public void regresarCalendarioMantenimiento() {

        coordinador.mostrarSeleccionUnidad();
    }
}
