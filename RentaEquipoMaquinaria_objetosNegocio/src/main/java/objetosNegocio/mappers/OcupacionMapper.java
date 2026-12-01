/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.mappers;

import DTO_negocio.OcupacionUnidadDTO;
import dominio.OcupacionUnidadEntidad;
import java.util.ArrayList;
import java.util.List;

public class OcupacionMapper {

    private OcupacionMapper() {
    }

    public static OcupacionUnidadEntidad aEntidad(OcupacionUnidadDTO dto) {
        if (dto == null) {
            return null;
        }
        OcupacionUnidadEntidad entidad = new OcupacionUnidadEntidad();
        entidad.setFechaInicio(dto.getFechaInicio());
        entidad.setFechaFin(dto.getFechaFin());
        entidad.setMotivoOcupacion(dto.getMotivoOcupacion());
        entidad.setEstadoOcupacion(dto.getEstadoOcupacion());
        return entidad;
    }

    public static OcupacionUnidadDTO aDTO(OcupacionUnidadEntidad entidad) {
        if (entidad == null) {
            return null;
        }
        OcupacionUnidadDTO dto = new OcupacionUnidadDTO();
        dto.setFechaInicio(entidad.getFechaInicio());
        dto.setFechaFin(entidad.getFechaFin());
        dto.setMotivoOcupacion(entidad.getMotivoOcupacion());
        dto.setEstadoOcupacion(entidad.getEstadoOcupacion());
        return dto;
    }

    public static List<OcupacionUnidadDTO> aDTOLista(List<OcupacionUnidadEntidad> ocupaciones) {
        List<OcupacionUnidadDTO> lista = new ArrayList<>();
        if (ocupaciones != null) {
            for (OcupacionUnidadEntidad entidad : ocupaciones) {
                lista.add(aDTO(entidad));
            }
        }
        return lista;
    }

    public static List<OcupacionUnidadEntidad> aEntidadLista(List<OcupacionUnidadDTO> dtos) {
        List<OcupacionUnidadEntidad> lista = new ArrayList<>();
        if (dtos != null) {
            for (OcupacionUnidadDTO dto : dtos) {
                lista.add(aEntidad(dto));
            }
        }
        return lista;
    }
}
