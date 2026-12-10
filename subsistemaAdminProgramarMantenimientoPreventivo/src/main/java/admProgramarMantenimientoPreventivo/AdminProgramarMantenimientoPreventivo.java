/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package admProgramarMantenimientoPreventivo;

import DTO_negocio.EquipoDTO;
import DTO_negocio.UnidadFisicaDTO;
import java.util.List;
import objetosNegocio.BO.EquipoBO;
import objetosNegocio.BO.IEquipoBO;
import objetosNegocio.BO.UnidadFisicaBO;
import objetosNegocio.BO.IUnidadFisicaBO;
import DTO_negocio.MantenimientoPreventivoDTO;
import java.time.LocalDate;
import objetosNegocio.BO.IMantenimientoPreventivoBO;
import objetosNegocio.BO.MantenimientoPreventivoBO;
import objetosNegocio.BO.IOcupacionUnidadBO;
import objetosNegocio.BO.OcupacionUnidadBO;
import Excepciones_PMP.NegocioException;

/**
 *
 * @author alexg
 */
public class AdminProgramarMantenimientoPreventivo implements IAdminProgramarMantenimientoPreventivo {

    private final GestorDisponibilidad gestorDisponibilidad;
    private final GestorMantenimiento gestorMantenimiento;

    public AdminProgramarMantenimientoPreventivo() {

        IEquipoBO equipoBO = new EquipoBO();
        IUnidadFisicaBO unidadFisicaBO = new UnidadFisicaBO();
        IMantenimientoPreventivoBO mantenimientoBO = new MantenimientoPreventivoBO();
        IOcupacionUnidadBO ocupacionUnidadBO = new OcupacionUnidadBO();

        this.gestorDisponibilidad = new GestorDisponibilidad(equipoBO, unidadFisicaBO);

        this.gestorMantenimiento = new GestorMantenimiento(mantenimientoBO, unidadFisicaBO, ocupacionUnidadBO);
    }

    @Override
    public List<EquipoDTO> consultarEquipos() {
        return gestorDisponibilidad.consultarEquipos();
    }

    @Override
    public List<UnidadFisicaDTO> consultarUnidades(Long idEquipo) {
        return gestorDisponibilidad.consultarUnidades(idEquipo);
    }

    @Override
    public MantenimientoPreventivoDTO consultarMantenimientoAnterior(Long idUnidad) {
        return gestorMantenimiento.consultarMantenimientoAnterior(idUnidad);
    }

    @Override
    public String verificarDisponibilidad(Long idUnidad) {

        return gestorDisponibilidad.verificarDisponibilidad(idUnidad);
    }

    @Override
    public boolean validarPeriodo(Long idUnidad, LocalDate fechaInicio, LocalDate fechaFin) throws NegocioException {

        return gestorMantenimiento.validarPeriodo(idUnidad, fechaInicio, fechaFin);
    }

    @Override
    public boolean asignarMantenimiento(MantenimientoPreventivoDTO mantenimiento) throws NegocioException {

        return gestorMantenimiento.asignarMantenimiento(mantenimiento);
    }

    @Override
    public List<MantenimientoPreventivoDTO> consultarMantenimientos(Long idUnidad) {

        return gestorMantenimiento.consultarMantenimientos(idUnidad);
    }

}
