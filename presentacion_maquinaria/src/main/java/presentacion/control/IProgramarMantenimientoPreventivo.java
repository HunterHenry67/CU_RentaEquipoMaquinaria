/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package presentacion.control;

import java.time.LocalDate;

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

    void confirmarSeleccionUnidad(Long idEquipo, Long idUnidad);

    void seleccionarPeriodo(LocalDate fechaInicio, LocalDate fechaFin, String motivo);

    void regresarSeleccionUnidad();

    void regresarSeleccionPeriodo();

    void asignarMantenimiento();

    void abrirCalendarioMantenimiento(Long idEquipo, Long idUnidad);

    void regresarCalendarioMantenimiento();
}
