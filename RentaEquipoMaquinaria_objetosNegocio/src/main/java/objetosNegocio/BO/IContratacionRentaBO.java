/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package objetosNegocio.BO;

import DTO_negocio.ContratacionRentaDTO;
import DTO_negocio.DecisionClienteDTO;

/**
 *
 * @author gaelc
 */
public interface IContratacionRentaBO {
    
    void guardarDecision(DecisionClienteDTO decision);
    ContratacionRentaDTO guardarContratacion(ContratacionRentaDTO contratacion);
    
}
