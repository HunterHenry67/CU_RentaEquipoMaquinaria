/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package admProgramarMantenimientoPreventivo;

import DTO_negocio.EquipoDTO;
import DTO_negocio.UnidadFisicaDTO;
import java.util.List;
import DTO_negocio.MantenimientoPreventivoDTO;

/**
 *
 * @author alexg
 */
public interface IAdminProgramarMantenimientoPreventivo {

    List<EquipoDTO> consultarEquipos();

    List<UnidadFisicaDTO> consultarUnidades(Long idEquipo);

    MantenimientoPreventivoDTO consultarMantenimientoAnterior(Long idUnidad);
}
