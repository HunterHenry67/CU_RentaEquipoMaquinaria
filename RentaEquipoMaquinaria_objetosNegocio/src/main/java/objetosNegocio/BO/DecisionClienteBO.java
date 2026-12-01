/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.DecisionClienteDTO;
import objetosNegocio.mappers.DecisionClienteMapper;

public class DecisionClienteBO implements IDecisionClienteBO {

    private final IAlmacenTemporal almacen;

    public DecisionClienteBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    @Override
    public DecisionClienteDTO registrarDecision(String folio, DecisionClienteDTO decision) {
        if (folio == null || decision == null) {
            return null;
        }
        return DecisionClienteMapper.aDTO(almacen.registrarDecision(folio, DecisionClienteMapper.aEntidad(decision)));
    }
}
