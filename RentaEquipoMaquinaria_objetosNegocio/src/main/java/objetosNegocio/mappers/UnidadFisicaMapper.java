/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.mappers;

import DTO_negocio.UnidadFisicaDTO;
import dominio.UnidadFisicaEntidad;
import java.util.ArrayList;
import java.util.List;

public class UnidadFisicaMapper {

    private UnidadFisicaMapper() {
    }

    public static UnidadFisicaEntidad aEntidad(UnidadFisicaDTO dto) {
        if (dto == null) {
            return null;
        }
        UnidadFisicaEntidad entidad = new UnidadFisicaEntidad();
        entidad.setIdUnidad(dto.getIdUnidad());
        entidad.setNumeroEconomico(dto.getNumeroEconomico());
        entidad.setEstadoUnidad(dto.getEstadoUnidad());
        entidad.setUbicacion(dto.getUbicacion());
        entidad.setHorasUso(dto.getHorasUso());
        entidad.setOcupaciones(OcupacionMapper.aEntidadLista(dto.getOcupaciones()));
        return entidad;
    }

    public static UnidadFisicaDTO aDTO(UnidadFisicaEntidad unidad) {
        if (unidad == null) {
            return null;
        }
        return new UnidadFisicaDTO(unidad.getIdUnidad(), unidad.getNumeroEconomico(), unidad.getEstadoUnidad(),
                unidad.getUbicacion(), unidad.getHorasUso(), OcupacionMapper.aDTOLista(unidad.getOcupaciones()));
    }

    public static List<UnidadFisicaDTO> aDTOLista(List<UnidadFisicaEntidad> unidades) {
        List<UnidadFisicaDTO> lista = new ArrayList<>();
        if (unidades != null) {
            for (UnidadFisicaEntidad entidad : unidades) {
                lista.add(aDTO(entidad));
            }
        }
        return lista;
    }

    public static List<UnidadFisicaEntidad> aEntidadLista(List<UnidadFisicaDTO> dtos) {
        List<UnidadFisicaEntidad> lista = new ArrayList<>();
        if (dtos != null) {
            for (UnidadFisicaDTO dto : dtos) {
                lista.add(aEntidad(dto));
            }
        }
        return lista;
    }
}
