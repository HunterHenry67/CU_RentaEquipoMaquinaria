/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentacion.control;

import DTO_negocio.EquipoDTO;
import java.util.List;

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
        List<EquipoDTO> equipos = null;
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
}
