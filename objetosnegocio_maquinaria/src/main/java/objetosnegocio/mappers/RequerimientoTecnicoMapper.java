package objetosnegocio.mappers;

import Entidades.RequerimientoTecnico;
import java.util.ArrayList;
import java.util.List;
import objetosdto.RequerimientoTecnicoDTO;

/**
 * Convierte entre RequerimientoTecnico y RequerimientoTecnicoDTO.
 */
public class RequerimientoTecnicoMapper {

    public static RequerimientoTecnicoDTO toDTO(RequerimientoTecnico requerimientoTecnico) {
        if (requerimientoTecnico == null) {
            return null;
        }
        RequerimientoTecnicoDTO dto = new RequerimientoTecnicoDTO();
        dto.setCaracteristica(requerimientoTecnico.getCaracteristica());
        dto.setValorRequerido(requerimientoTecnico.getValorRequerido());
        dto.setUnidadMedida(requerimientoTecnico.getUnidadMedida());
        dto.setTipoLimite(requerimientoTecnico.getTipoLimite());
        return dto;
    }

    public static RequerimientoTecnico toEntity(RequerimientoTecnicoDTO dto) {
        if (dto == null) {
            return null;
        }
        RequerimientoTecnico requerimientoTecnico = new RequerimientoTecnico();
        requerimientoTecnico.setCaracteristica(dto.getCaracteristica());
        requerimientoTecnico.setValorRequerido(dto.getValorRequerido());
        requerimientoTecnico.setUnidadMedida(dto.getUnidadMedida());
        requerimientoTecnico.setTipoLimite(dto.getTipoLimite());
        return requerimientoTecnico;
    }

    public static List<RequerimientoTecnicoDTO> toDTOList(List<RequerimientoTecnico> lista) {
        if (lista == null) {
            return null;
        }
        List<RequerimientoTecnicoDTO> dtos = new ArrayList<>();
        for (RequerimientoTecnico requerimientoTecnico : lista) {
            dtos.add(toDTO(requerimientoTecnico));
        }
        return dtos;
    }

    public static List<RequerimientoTecnico> toEntityList(List<RequerimientoTecnicoDTO> lista) {
        if (lista == null) {
            return null;
        }
        List<RequerimientoTecnico> entidades = new ArrayList<>();
        for (RequerimientoTecnicoDTO dto : lista) {
            entidades.add(toEntity(dto));
        }
        return entidades;
    }
}
