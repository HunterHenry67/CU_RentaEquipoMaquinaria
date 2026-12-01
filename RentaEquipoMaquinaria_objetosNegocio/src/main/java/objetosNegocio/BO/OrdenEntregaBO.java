/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DAO.IAlmacenTemporal;
import DTO_negocio.OrdenEntregaDTO;

/**
 *
 * @author gaelc
 */
public class OrdenEntregaBO implements IOrdenEntregaBO{
    
    private final IAlmacenTemporal almacenTemporal;

    public OrdenEntregaBO(IAlmacenTemporal almacenTemporal) {
        this.almacenTemporal = almacenTemporal;
    }
   
    @Override
    public OrdenEntregaDTO guardarOrdenEntrega(OrdenEntregaDTO orden) {
        almacenTemporal.guardarOrdenEntrega(orden);
        return orden;
    }
    
}
