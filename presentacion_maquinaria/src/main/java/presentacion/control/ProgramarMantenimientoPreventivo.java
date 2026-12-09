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

/**
 *
 * @author alexg
 */
public class ProgramarMantenimientoPreventivo implements IProgramarMantenimientoPreventivo {

    private ICoordinadorAplicacion coordinador;
    private final IAdminProgramarMantenimientoPreventivo subsistema;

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
        coordinador.mostrarSeleccionPeriodo();
    }

    @Override
    public void abrirResumenMantenimiento() {
        coordinador.mostrarResumenMantenimiento();
    }

    @Override
    public void seleccionarEquipo(Long idEquipo) {

        List<UnidadFisicaDTO> unidades = subsistema.consultarUnidades(idEquipo);

        coordinador.mostrarUnidades(unidades);
    }

    @Override
    public void seleccionarUnidad(Long idUnidad) {

        MantenimientoPreventivoDTO mantenimiento = subsistema.consultarMantenimientoAnterior(idUnidad);

        coordinador.mostrarMantenimientoAnterior(mantenimiento);
    }
}
