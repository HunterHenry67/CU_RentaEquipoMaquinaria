/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import Entidades.AccesorioEntidad;
import Entidades.EquipoEntidad;
import java.util.ArrayList;
import java.util.List;
import objetosdto.AccesorioDTO;
import objetosdto.EquipoDTO;

/**
 *
 * @author BALAMRUSH
 */
public class EquipoMapper {
    
    
    public static EquipoEntidad aEntidad(EquipoDTO dto){
        if(dto == null){
            return null;
        }
        EquipoEntidad entidad = new EquipoEntidad();
        entidad.setIdEquipo(dto.getIdEquipo());
        entidad.setMarca(dto.getMarca());
        entidad.setModelo(dto.getModelo());
        entidad.setPotencia(dto.getPotencia());
        entidad.setPeso(dto.getPeso());
        entidad.setAnchoOperacion(dto.getAnchoOperacion());
        entidad.setProfundidadExcavacion(dto.getProfundidadExcavacion());
        entidad.setCostoDiario(dto.getCostoDiario());
        List<AccesorioEntidad> accesorios = new ArrayList<>();
        if(entidad.getAccesorios() != null){
            for(AccesorioDTO accesorio : dto.getAccesorios()){
                accesorios.add(accesorioEntidad(accesorio));
            }
        }
        entidad.setAccesorios(accesorios);
        return entidad;
    }
    
    public static EquipoDTO aDTO(EquipoEntidad equipo){
        if(equipo == null){
            return null;
        }
        EquipoDTO dto = new EquipoDTO();
        dto.setIdEquipo(equipo.getIdEquipo());
        dto.setMarca(equipo.getMarca());
        dto.setModelo(equipo.getModelo());
        dto.setPotencia(equipo.getPotencia());
        dto.setPeso(equipo.getPeso());
        dto.setAnchoOperacion(equipo.getAnchoOperacion());
        dto.setProfundidadExcavacion(equipo.getProfundidadExcavacion());
        dto.setCostoDiario(equipo.getCostoDiario());
        List<AccesorioDTO> accesorios = new ArrayList<>();
        if(dto.getAccesorios() != null){
            for(AccesorioEntidad accesorio : equipo.getAccesorios()){
                accesorios.add(accesorioDTO(accesorio));
            }
        }
        dto.setAccesorios(accesorios);
        return dto;
        
    }
    
    public static AccesorioEntidad accesorioEntidad(AccesorioDTO dto){
        AccesorioEntidad entidad = new AccesorioEntidad();
        dto.setIdAccesorio(entidad.getIdAccesorio());
        dto.setNombre(entidad.getNombre());
        dto.setTipo(entidad.getTipo());
        dto.setCostoRenta(entidad.getCostoRenta());
        dto.setEsObligatorio(entidad.getEsObligatorio());
        return entidad;
    }
    
    public static AccesorioDTO accesorioDTO(AccesorioEntidad accesorio){
        AccesorioDTO dto = new AccesorioDTO();
        accesorio.setIdAccesorio(dto.getIdAccesorio());
        accesorio.setNombre(dto.getNombre());
        accesorio.setTipo(dto.getTipo());
        accesorio.setCostoRenta(dto.getCostoRenta());
        accesorio.setEsObligatorio(dto.getEsObligatorio());
        return dto;
    }
}
