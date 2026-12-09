/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package admProgramarMantenimientoPreventivo;

import DTO_negocio.MantenimientoPreventivoDTO;
import objetosNegocio.BO.IMantenimientoPreventivoBO;
/**
 *
 * @author alexg
 */
public class GestorMantenimiento {

    private final IMantenimientoPreventivoBO mantenimientoBO;

    public GestorMantenimiento(IMantenimientoPreventivoBO mantenimientoBO) {

        this.mantenimientoBO = mantenimientoBO;
    }

    public MantenimientoPreventivoDTO consultarMantenimientoAnterior(Long idUnidad) {

        return mantenimientoBO.consultarMantenimientoAnterior(idUnidad);
    }

}
