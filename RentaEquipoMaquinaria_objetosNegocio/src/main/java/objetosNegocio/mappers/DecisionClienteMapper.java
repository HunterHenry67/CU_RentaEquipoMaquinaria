/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.mappers;

import DTO_negocio.DecisionClienteDTO;
import dominio.DecisionClienteEntidad;

public class DecisionClienteMapper {

    private DecisionClienteMapper() {
    }

    public static DecisionClienteEntidad aEntidad(DecisionClienteDTO dto) {
        if (dto == null) {
            return null;
        }
        DecisionClienteEntidad entidad = new DecisionClienteEntidad();
        entidad.setFechaDecision(dto.getFechaDecision());
        entidad.setTipoDecision(dto.getTipoDecision());
        entidad.setObservaciones(dto.getObservaciones());
        return entidad;
    }

    public static DecisionClienteDTO aDTO(DecisionClienteEntidad entidad) {
        if (entidad == null) {
            return null;
        }
        DecisionClienteDTO dto = new DecisionClienteDTO();
        dto.setFechaDecision(entidad.getFechaDecision());
        dto.setTipoDecision(entidad.getTipoDecision());
        dto.setObservaciones(entidad.getObservaciones());
        return dto;
    }
}
