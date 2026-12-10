/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package admProgramarMantenimientoPreventivo;

import DTO_negocio.MantenimientoPreventivoDTO;
import objetosNegocio.BO.IMantenimientoPreventivoBO;
import java.time.LocalDate;
import java.util.List;
import objetosNegocio.BO.IUnidadFisicaBO;
import objetosNegocio.BO.IOcupacionUnidadBO;
import Excepciones_PMP.NegocioException;

/**
 *
 * @author alexg
 */
public class GestorMantenimiento {

    private final IMantenimientoPreventivoBO mantenimientoBO;
    private final IUnidadFisicaBO unidadFisicaBO;
    private final IOcupacionUnidadBO ocupacionUnidadBO;

    public GestorMantenimiento(IMantenimientoPreventivoBO mantenimientoBO, IUnidadFisicaBO unidadFisicaBO, IOcupacionUnidadBO ocupacionUnidadBO) {

        this.mantenimientoBO = mantenimientoBO;
        this.unidadFisicaBO = unidadFisicaBO;
        this.ocupacionUnidadBO = ocupacionUnidadBO;
    }

    public MantenimientoPreventivoDTO consultarMantenimientoAnterior(Long idUnidad) {

        return mantenimientoBO.consultarMantenimientoAnterior(idUnidad);
    }

    public boolean validarPeriodo(Long idUnidad, LocalDate fechaInicio, LocalDate fechaFin) throws NegocioException {

        if (idUnidad == null) {
            throw new NegocioException("No se ha seleccionado una unidad física.");
        }

        if (fechaInicio == null || fechaFin == null) {
            throw new NegocioException("Las fechas del mantenimiento son obligatorias.");
        }

        if (fechaInicio.isBefore(LocalDate.now())) {
            throw new NegocioException("No se puede programar un mantenimiento en fechas pasadas.");
        }

        if (fechaFin.isBefore(fechaInicio)) {
            throw new NegocioException("La fecha final no puede ser anterior a la inicial.");
        }

        if (unidadFisicaBO.obtenerEstadoUnidad(idUnidad) == null) {
            throw new NegocioException("La unidad física no existe.");
        }

        if (ocupacionUnidadBO.existeConflicto(idUnidad, fechaInicio, fechaFin)) {
            throw new NegocioException("La unidad no está disponible durante el periodo seleccionado.");
        }

        return true;
    }

    public boolean asignarMantenimiento(MantenimientoPreventivoDTO mantenimiento) throws NegocioException{

        if (mantenimiento == null) {
            throw new NegocioException("No se proporcionaron los datos del mantenimiento.");
        }

        if (mantenimiento.getMotivo() == null || mantenimiento.getMotivo().isBlank()) {

            throw new NegocioException("El motivo del mantenimiento es obligatorio.");
        }

        Long idUnidad = mantenimiento.getIdUnidad();

        LocalDate inicio = mantenimiento.getFechaInicio();
        LocalDate fin = mantenimiento.getFechaFin();

        validarPeriodo(idUnidad, inicio, fin);

        if (inicio.equals(LocalDate.now())) {

            mantenimiento.setEstado("En curso");

        } else {

            mantenimiento.setEstado("Programado");
        }

        if (!mantenimientoBO.registrarMantenimiento(mantenimiento)) {

            throw new NegocioException("No fue posible registrar el mantenimiento preventivo.");
        }

        if (inicio.equals(LocalDate.now())) {

            unidadFisicaBO.actualizarEstadoUnidad(idUnidad, "En Mantenimiento");
        }

        return true;
    }

    public List<MantenimientoPreventivoDTO> consultarMantenimientos(Long idUnidad) {

        return mantenimientoBO.consultarMantenimientos(idUnidad);
    }

}
