/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.mappers;

import DTO_negocio.RequerimientoTecnicoDTO;
import dominio.RequerimientoTecnicoEntidad;
import java.util.ArrayList;
import java.util.List;

public class RequerimientoTecnicoMapper {

    private RequerimientoTecnicoMapper() {
    }

    public static RequerimientoTecnicoEntidad aEntidad(RequerimientoTecnicoDTO dto) {
        if (dto == null) {
            return null;
        }
        return new RequerimientoTecnicoEntidad(dto.getCaracteristica(), dto.getValorRequerido(), dto.getUnidadMedida(), dto.getTipoLimite());
    }

    public static RequerimientoTecnicoDTO aDTO(RequerimientoTecnicoEntidad entidad) {
        if (entidad == null) {
            return null;
        }
        return new RequerimientoTecnicoDTO(entidad.caracteristica(), entidad.valorRequerido(), entidad.unidadMedida(), entidad.tipoLimite());
    }

    public static List<RequerimientoTecnicoDTO> aDTOLista(List<RequerimientoTecnicoEntidad> requerimientos) {
        List<RequerimientoTecnicoDTO> lista = new ArrayList<>();
        if (requerimientos != null) {
            for (RequerimientoTecnicoEntidad entidad : requerimientos) {
                lista.add(aDTO(entidad));
            }
        }
        return lista;
    }

    public static List<RequerimientoTecnicoEntidad> aEntidadLista(List<RequerimientoTecnicoDTO> dtos) {
        List<RequerimientoTecnicoEntidad> lista = new ArrayList<>();
        if (dtos != null) {
            for (RequerimientoTecnicoDTO dto : dtos) {
                lista.add(aEntidad(dto));
            }
        }
        return lista;
    }
}
