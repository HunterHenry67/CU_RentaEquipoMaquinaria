/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package objetosNegocio.BO;

import DTO_negocio.MantenimientoPreventivoDTO;
import java.util.List;

/**
 *
 * @author alexg
 */
public interface IMantenimientoPreventivoBO {

    List<MantenimientoPreventivoDTO> consultarMantenimientos(Long idUnidad);

    MantenimientoPreventivoDTO consultarMantenimientoAnterior(Long idUnidad);
    
    boolean registrarMantenimiento(MantenimientoPreventivoDTO mantenimiento);
}
