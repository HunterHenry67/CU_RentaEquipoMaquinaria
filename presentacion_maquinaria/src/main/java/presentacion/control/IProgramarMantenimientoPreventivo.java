/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package presentacion.control;

/**
 *
 * @author alexg
 */
public interface IProgramarMantenimientoPreventivo {

    void abrirMenuPrincipal();

    void abrirSeleccionUnidad();

    void abrirSeleccionPeriodo();

    void abrirResumenMantenimiento();

    void seleccionarEquipo(Long idEquipo);

    void seleccionarUnidad(Long idUnidad);
}
