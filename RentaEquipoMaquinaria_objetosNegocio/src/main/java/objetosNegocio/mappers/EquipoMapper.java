/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.mappers;

import dominio.AccesorioEntidad;
import dominio.EquipoEntidad;
import java.util.ArrayList;
import java.util.List;
import DTO_negocio.AccesorioDTO;
import DTO_negocio.EquipoDTO;

/**
 *
 * @author BALAMRUSH
 */
public class EquipoMapper {

    public static EquipoEntidad aEntidad(EquipoDTO dto) {
        if (dto == null) {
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
        entidad.setAccesorios(accesoriosAEntidad(dto.getAccesorios()));
        return entidad;
    }

    public static EquipoDTO aDTO(EquipoEntidad equipo) {
        if (equipo == null) {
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
        dto.setAccesorios(accesoriosADTO(equipo.getAccesorios()));
        return dto;

    }

    public static List<AccesorioEntidad> accesoriosAEntidad(List<AccesorioDTO> dtos) {
        List<AccesorioEntidad> accesorios = new ArrayList<>();
        if (dtos != null) {
            for (AccesorioDTO accesorio : dtos) {
                accesorios.add(accesorioEntidad(accesorio));
            }
        }
        return accesorios;
    }

    public static List<AccesorioDTO> accesoriosADTO(List<AccesorioEntidad> entidades) {
        List<AccesorioDTO> accesorios = new ArrayList<>();
        if (entidades != null) {
            for (AccesorioEntidad accesorio : entidades) {
                accesorios.add(accesorioDTO(accesorio));
            }
        }
        return accesorios;
    }

    public static AccesorioEntidad accesorioEntidad(AccesorioDTO dto) {
        return AccesorioMapper.aEntidad(dto);
    }

    public static AccesorioDTO accesorioDTO(AccesorioEntidad accesorio) {
        return AccesorioMapper.aDTO(accesorio);
    }
}
