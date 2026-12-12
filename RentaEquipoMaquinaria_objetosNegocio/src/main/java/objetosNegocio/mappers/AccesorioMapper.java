/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.mappers;

import DTO_negocio.AccesorioDTO;
import dominio.AccesorioEntidad;
import java.util.ArrayList;
import java.util.List;

public class AccesorioMapper {

    private AccesorioMapper() {
    }

    public static AccesorioEntidad aEntidad(AccesorioDTO dto) {
        if (dto == null) {
            return null;
        }
        AccesorioEntidad entidad = new AccesorioEntidad();
        entidad.setIdAccesorio(dto.getIdAccesorio());
        entidad.setNombre(dto.getNombre());
        entidad.setTipo(dto.getTipo());
        entidad.setCostoRenta(dto.getCostoRenta());
        entidad.setEsObligatorio(dto.getEsObligatorio());
        entidad.setCantidadDisponible(dto.getCantidadDisponible());
        entidad.setCostoReposicion(dto.getCostoReposicion());
        return entidad;
    }

    public static AccesorioDTO aDTO(AccesorioEntidad entidad) {
        if (entidad == null) {
            return null;
        }
        AccesorioDTO dto = new AccesorioDTO();
        dto.setIdAccesorio(entidad.getIdAccesorio());
        dto.setNombre(entidad.getNombre());
        dto.setTipo(entidad.getTipo());
        dto.setCostoRenta(entidad.getCostoRenta());
        dto.setEsObligatorio(entidad.getEsObligatorio());
        dto.setCantidadDisponible(entidad.getCantidadDisponible());
        dto.setCostoReposicion(entidad.getCostoReposicion());
        return dto;
    }

    public static List<AccesorioDTO> aDTOLista(List<AccesorioEntidad> accesorios) {
        List<AccesorioDTO> lista = new ArrayList<>();
        if (accesorios != null) {
            for (AccesorioEntidad entidad : accesorios) {
                lista.add(aDTO(entidad));
            }
        }
        return lista;
    }

    public static List<AccesorioEntidad> aEntidadLista(List<AccesorioDTO> dtos) {
        List<AccesorioEntidad> lista = new ArrayList<>();
        if (dtos != null) {
            for (AccesorioDTO dto : dtos) {
                lista.add(aEntidad(dto));
            }
        }
        return lista;
    }
}
