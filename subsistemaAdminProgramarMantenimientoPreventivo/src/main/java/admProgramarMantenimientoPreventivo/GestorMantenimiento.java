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

    public boolean validarPeriodo(Long idUnidad, LocalDate fechaInicio, LocalDate fechaFin) {

        if (idUnidad == null || fechaInicio == null || fechaFin == null) {

            return false;
        }

        if (fechaInicio.isBefore(LocalDate.now()) || fechaFin.isBefore(fechaInicio)) {

            return false;
        }

        if (unidadFisicaBO.obtenerEstadoUnidad(idUnidad) == null) {
            return false;
        }

        return !ocupacionUnidadBO.existeConflicto(idUnidad, fechaInicio, fechaFin);
    }

    public boolean asignarMantenimiento(MantenimientoPreventivoDTO mantenimiento) {

        if (mantenimiento == null || mantenimiento.getMotivo() == null || mantenimiento.getMotivo().isBlank()) {

            return false;
        }

        Long idUnidad = mantenimiento.getIdUnidad();

        LocalDate inicio = mantenimiento.getFechaInicio();
        LocalDate fin = mantenimiento.getFechaFin();

        if (!validarPeriodo(idUnidad, inicio, fin)) {

            return false;
        }

        if (inicio.equals(LocalDate.now())) {

            mantenimiento.setEstado("En curso");


        } else {

            mantenimiento.setEstado("Programado");

        }

        if (!mantenimientoBO.registrarMantenimiento(mantenimiento)) {

            return false;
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
