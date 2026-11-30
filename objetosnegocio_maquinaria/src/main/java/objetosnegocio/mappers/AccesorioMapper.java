package objetosnegocio.mappers;

import Entidades.AccesorioEntidad;
import java.util.ArrayList;
import java.util.List;
import objetosdto.AccesorioDTO;

/**
 * Convierte entre AccesorioEntidad y AccesorioDTO.
 */
public class AccesorioMapper {

    public static AccesorioDTO toDTO(AccesorioEntidad accesorio) {
        if (accesorio == null) {
            return null;
        }
        AccesorioDTO dto = new AccesorioDTO();
        dto.setIdAccesorio(accesorio.getIdAccesorio());
        dto.setNombre(accesorio.getNombre());
        dto.setTipo(accesorio.getTipo());
        dto.setCostoRenta(accesorio.getCostoRenta());
        dto.setEsObligatorio(accesorio.getEsObligatorio());
        return dto;
    }

    public static AccesorioEntidad toEntity(AccesorioDTO dto) {
        if (dto == null) {
            return null;
        }
        AccesorioEntidad accesorio = new AccesorioEntidad();
        accesorio.setIdAccesorio(dto.getIdAccesorio());
        accesorio.setNombre(dto.getNombre());
        accesorio.setTipo(dto.getTipo());
        accesorio.setCostoRenta(dto.getCostoRenta());
        accesorio.setEsObligatorio(dto.getEsObligatorio());
        return accesorio;
    }

    public static List<AccesorioDTO> toDTOList(List<AccesorioEntidad> lista) {
        if (lista == null) {
            return null;
        }
        List<AccesorioDTO> dtos = new ArrayList<>();
        for (AccesorioEntidad accesorio : lista) {
            dtos.add(toDTO(accesorio));
        }
        return dtos;
    }

    public static List<AccesorioEntidad> toEntityList(List<AccesorioDTO> lista) {
        if (lista == null) {
            return null;
        }
        List<AccesorioEntidad> entidades = new ArrayList<>();
        for (AccesorioDTO dto : lista) {
            entidades.add(toEntity(dto));
        }
        return entidades;
    }
}
