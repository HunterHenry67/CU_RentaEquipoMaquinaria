/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.mappers;

import DTO_negocio.DetalleDanioDTO;
import DTO_negocio.ReporteDanioDTO;
import dominio.DetalleDanioEntidad;
import dominio.ReporteDanioEntidad;
import java.time.LocalDate;

/**
 *
 * @author BALAMRUSH
 */
public class ReporteDanioMapper {
    
    public ReporteDanioMapper(){
        
    }
    
    public static ReporteDanioEntidad aEntidad(ReporteDanioDTO dto){
        if(dto == null){
            return null;
        }
        ReporteDanioEntidad entidad = new ReporteDanioEntidad();
        entidad.setIdRegistroDanio(dto.getUnidad().getIdUnidad());
        entidad.setEstado(dto.getEstado());
        entidad.setFechaRegistro(LocalDate.now());
        for(DetalleDanioDTO detalle : dto.getDetalles()){
            entidad.agregarDetalle(detalleAEntidad(detalle));
        }
        return entidad;
    }
    
    public static DetalleDanioEntidad detalleAEntidad(DetalleDanioDTO dto){
        if(dto == null){
            return null;
        }
        DetalleDanioEntidad entidad = new DetalleDanioEntidad();
        entidad.setIdDetalleDanio(dto.getIdDetalleDannio());
        entidad.setNombre(dto.getNombre());
        entidad.setPrioridad(dto.getPrioridad());
        entidad.setGravedad(dto.getGravedad());
        entidad.setDescripcion(dto.getDescripcion());
        return entidad;
    }
    
    public static DetalleDanioDTO detalleDanioaDTO(DetalleDanioEntidad entidad){
        if(entidad == null){
            return null;
        }
        DetalleDanioDTO dto = new DetalleDanioDTO();
        dto.setIdDetalleDannio(entidad.getIdDetalleDanio());
        dto.setNombre(entidad.getNombre());
        dto.setPrioridad(entidad.getPrioridad());
        dto.setGravedad(entidad.getGravedad());
        dto.setDescripcion(entidad.getDescripcion());
        return dto;
    }
    
}
