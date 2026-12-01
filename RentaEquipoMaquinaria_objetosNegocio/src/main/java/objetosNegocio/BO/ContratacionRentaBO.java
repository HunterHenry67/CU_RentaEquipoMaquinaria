/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DAO.IAlmacenTemporal;
import DTO_negocio.ContratacionRentaDTO;
import DTO_negocio.DecisionClienteDTO;

/**
 *
 * @author gaelc
 */
public class ContratacionRentaBO implements IContratacionRentaBO{

    private final IAlmacenTemporal almacenTemporal;

    public ContratacionRentaBO(IAlmacenTemporal almacenTemporal) {
        this.almacenTemporal = almacenTemporal;
    }
    
    @Override
    public void guardarDecision(DecisionClienteDTO decision) {
        almacenTemporal.guardarDecision(decision);
    }

    @Override
    public ContratacionRentaDTO guardarContratacion(ContratacionRentaDTO contratacion) {
        almacenTemporal.guardarContratacion(contratacion);
        return contratacion;
    }

    
}
