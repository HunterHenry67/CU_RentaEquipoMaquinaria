/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package admProgramarMantenimientoPreventivo;

import DTO_negocio.EquipoDTO;
import DTO_negocio.UnidadFisicaDTO;
import java.util.List;
import DTO_negocio.MantenimientoPreventivoDTO;
import java.time.LocalDate;
import Excepciones_PMP.NegocioException;

/**
 *
 * @author alexg
 */
public interface IAdminProgramarMantenimientoPreventivo {


    List<EquipoDTO> consultarEquipos();

    List<UnidadFisicaDTO> consultarUnidades(Long idEquipo);

    MantenimientoPreventivoDTO consultarMantenimientoAnterior(Long idUnidad);

    String verificarDisponibilidad(Long idUnidad);

    boolean validarPeriodo(Long idUnidad, LocalDate fechaInicio, LocalDate fechaFin) throws NegocioException;

    boolean asignarMantenimiento(MantenimientoPreventivoDTO mantenimiento) throws NegocioException;

    List<MantenimientoPreventivoDTO> consultarMantenimientos(Long idUnidad);
}
