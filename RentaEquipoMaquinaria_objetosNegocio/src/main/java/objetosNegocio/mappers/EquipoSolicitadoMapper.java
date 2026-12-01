/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.mappers;

import DTO_negocio.EquipoSolicitadoDTO;
import dominio.EquipoSolicitadoEntidad;
import java.util.ArrayList;
import java.util.List;

public class EquipoSolicitadoMapper {

    private EquipoSolicitadoMapper() {
    }

    public static EquipoSolicitadoEntidad aEntidad(EquipoSolicitadoDTO dto) {
        if (dto == null) {
            return null;
        }
        EquipoSolicitadoEntidad entidad = new EquipoSolicitadoEntidad();
        entidad.setDescripcionEquipo(dto.getDescripcionEquipo());
        entidad.setCantidad(dto.getCantidad());
        return entidad;
    }

    public static EquipoSolicitadoDTO aDTO(EquipoSolicitadoEntidad entidad) {
        if (entidad == null) {
            return null;
        }
        EquipoSolicitadoDTO dto = new EquipoSolicitadoDTO();
        dto.setDescripcionEquipo(entidad.getDescripcionEquipo());
        dto.setCantidad(entidad.getCantidad());
        return dto;
    }

    public static List<EquipoSolicitadoDTO> aDTOLista(List<EquipoSolicitadoEntidad> equipos) {
        List<EquipoSolicitadoDTO> lista = new ArrayList<>();
        if (equipos != null) {
            for (EquipoSolicitadoEntidad entidad : equipos) {
                lista.add(aDTO(entidad));
            }
        }
        return lista;
    }

    public static List<EquipoSolicitadoEntidad> aEntidadLista(List<EquipoSolicitadoDTO> dtos) {
        List<EquipoSolicitadoEntidad> lista = new ArrayList<>();
        if (dtos != null) {
            for (EquipoSolicitadoDTO dto : dtos) {
                lista.add(aEntidad(dto));
            }
        }
        return lista;
    }
}
