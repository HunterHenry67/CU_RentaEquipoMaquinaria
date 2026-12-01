/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.mappers;

import DTO_negocio.OrdenEntregaDTO;
import dominio.OrdenEntregaEntidad;

public class OrdenEntregaMapper {

    private OrdenEntregaMapper() {
    }

    public static OrdenEntregaEntidad aEntidad(OrdenEntregaDTO dto) {
        if (dto == null) {
            return null;
        }
        OrdenEntregaEntidad entidad = new OrdenEntregaEntidad();
        entidad.setIdOrdenEntrega(dto.getIdOrdenEntrega());
        entidad.setFechaGeneracion(dto.getFechaGeneracion());
        entidad.setFechaEntrega(dto.getFechaEntrega());
        entidad.setDireccionEntrega(dto.getDireccionEntrega());
        entidad.setHorario(dto.getHorario());
        entidad.setEstadoOrden(dto.getEstadoOrden());
        return entidad;
    }

    public static OrdenEntregaDTO aDTO(OrdenEntregaEntidad entidad) {
        if (entidad == null) {
            return null;
        }
        OrdenEntregaDTO dto = new OrdenEntregaDTO();
        dto.setIdOrdenEntrega(entidad.getIdOrdenEntrega());
        dto.setFechaGeneracion(entidad.getFechaGeneracion());
        dto.setFechaEntrega(entidad.getFechaEntrega());
        dto.setDireccionEntrega(entidad.getDireccionEntrega());
        dto.setHorario(entidad.getHorario());
        dto.setEstadoOrden(entidad.getEstadoOrden());
        return dto;
    }
}
