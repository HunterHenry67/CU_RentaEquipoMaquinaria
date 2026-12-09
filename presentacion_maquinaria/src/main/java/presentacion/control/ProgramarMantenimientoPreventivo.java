/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentacion.control;

/**
 *
 * @author alexg
 */
public class ProgramarMantenimientoPreventivo implements IProgramarMantenimientoPreventivo {

    private ICoordinadorAplicacion coordinador;

    public ProgramarMantenimientoPreventivo() {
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
        coordinador.mostrarSeleccionUnidad();
    }

    @Override
    public void abrirSeleccionPeriodo() {
        coordinador.mostrarSeleccionPeriodo();
    }

    @Override
    public void abrirResumenMantenimiento() {
        coordinador.mostrarResumenMantenimiento();
    }
}
