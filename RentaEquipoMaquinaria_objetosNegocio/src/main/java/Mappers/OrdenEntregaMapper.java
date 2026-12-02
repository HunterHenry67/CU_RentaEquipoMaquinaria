/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import Entidades.OrdenEntregaEntidad;
import objetosdto.OrdenEntregaDTO;

/**
 *
 * @author BALAMRUSH
 */
public class OrdenEntregaMapper {
    
    public static OrdenEntregaDTO aDTO(OrdenEntregaEntidad ordenEntrega){
        if(ordenEntrega == null){
            return null;
        }
        OrdenEntregaDTO dto = new OrdenEntregaDTO();
        dto.setIdOrdenEntrega(ordenEntrega.getIdOrdenEntrega());
        dto.setFechaGeneracion(ordenEntrega.getFechaGeneracion());
        dto.setFechaEntrega(ordenEntrega.getFechaEntrega());
        dto.setDireccionEntrega(ordenEntrega.getDireccionEntrega());
        dto.setHorario(ordenEntrega.getHorario());
        dto.setEstadoOrden(ordenEntrega.getEstadoOrden());
        dto.setFolioSolicitud(ordenEntrega.getFolioSolicitud());      
        return dto;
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
        entidad.setFolioSolicitud(dto.getFolioSolicitud());
        return entidad;
    }
    
    
}
