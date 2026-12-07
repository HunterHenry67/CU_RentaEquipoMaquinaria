/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.mappers;

import DTO_negocio.DetalleDanioDTO;
import DTO_negocio.ReporteDanioDTO;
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
        for(DetalleDanioDTO detalles : dto.getDetalles()){
            entidad.setDetalles(detalles);
        }
    }
    
}
