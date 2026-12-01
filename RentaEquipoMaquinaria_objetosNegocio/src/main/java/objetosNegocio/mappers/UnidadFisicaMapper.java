/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.mappers;

import dominio.OcupacionUnidadEntidad;
import dominio.UnidadFisicaEntidad;
import java.util.ArrayList;
import java.util.List;
import DTO_negocio.OcupacionUnidadDTO;
import DTO_negocio.UnidadFisicaDTO;

/**
 *
 * @author BALAMRUSH
 */
public class UnidadFisicaMapper {
    
    public static UnidadFisicaDTO aDTO(UnidadFisicaEntidad unidadFisica){
        if(unidadFisica == null){
            return null;
        }
        UnidadFisicaDTO dto = new UnidadFisicaDTO();
        dto.setIdUnidad(unidadFisica.getIdUnidad());
        dto.setNumeroEconomico(unidadFisica.getNumeroEconomico());
        dto.setEstadoUnidad(unidadFisica.getEstadoUnidad());
        dto.setUbicacion(unidadFisica.getUbicacion());
        dto.setHorasUso(unidadFisica.getHorasUso());
        List<OcupacionUnidadDTO> ocupaciones = new ArrayList<>();
        if(unidadFisica.getOcupaciones() != null){
            for(OcupacionUnidadEntidad entidad : unidadFisica.getOcupaciones()){
                OcupacionUnidadDTO oe = new OcupacionUnidadDTO();
                oe.setFechaInicio(entidad.getFechaInicio());
                oe.setFechaFin(entidad.getFechaFin());
                oe.setMotivoOcupacion(entidad.getMotivoOcupacion());
                oe.setEstadoOcupacion(entidad.getEstadoOcupacion());
                ocupaciones.add(oe);
            }
        }
        dto.setOcupaciones(ocupaciones);
        return dto;   
    }
    
    public static UnidadFisicaEntidad aEntidad(UnidadFisicaDTO dto){
        if(dto == null){
            return null;
        }
        UnidadFisicaEntidad entidad = new UnidadFisicaEntidad();
        entidad.setIdUnidad(dto.getIdUnidad());
        entidad.setNumeroEconomico(dto.getNumeroEconomico());
        entidad.setEstadoUnidad(dto.getEstadoUnidad());
        entidad.setUbicacion(dto.getUbicacion());
        entidad.setHorasUso(dto.getHorasUso());
        List<OcupacionUnidadEntidad> ocupaciones = new ArrayList<>();
        if(dto.getOcupaciones() !=  null){
            for(OcupacionUnidadDTO oDTO : dto.getOcupaciones()){
                OcupacionUnidadEntidad oe = new OcupacionUnidadEntidad();
                oe.setFechaInicio(oDTO.getFechaInicio());
                oe.setFechaFin(oDTO.getFechaFin());
                oe.setMotivoOcupacion(oDTO.getMotivoOcupacion());
                oe.setEstadoOcupacion(oDTO.getEstadoOcupacion());
                ocupaciones.add(oe);
            }
        }
        entidad.setOcupaciones(ocupaciones);
        return entidad;
    }
}
