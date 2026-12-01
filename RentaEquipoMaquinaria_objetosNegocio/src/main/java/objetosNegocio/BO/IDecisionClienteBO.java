/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DTO_negocio.DecisionClienteDTO;

public interface IDecisionClienteBO {

    DecisionClienteDTO registrarDecision(String folio, DecisionClienteDTO decision);
}
