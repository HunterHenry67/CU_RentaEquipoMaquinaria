package objetosnegocio.mappers;

import Entidades.EquipoSolicitadoEntidad;
import java.util.ArrayList;
import java.util.List;
import objetosdto.EquipoSolicitadoDTO;

/**
 * Convierte entre EquipoSolicitadoEntidad y EquipoSolicitadoDTO.
 */
public class EquipoSolicitadoMapper {

    public static EquipoSolicitadoDTO toDTO(EquipoSolicitadoEntidad equipoSolicitado) {
        if (equipoSolicitado == null) {
            return null;
        }
        EquipoSolicitadoDTO dto = new EquipoSolicitadoDTO();
        dto.setDescripcionEquipo(equipoSolicitado.getDescripcionEquipo());
        dto.setCantidad(equipoSolicitado.getCantidad());
        dto.setEvaluacion(EvaluacionTecnicaMapper.toDTO(equipoSolicitado.getEvaluacion()));
        return dto;
    }

    public static EquipoSolicitadoEntidad toEntity(EquipoSolicitadoDTO dto) {
        if (dto == null) {
            return null;
        }
        EquipoSolicitadoEntidad equipoSolicitado = new EquipoSolicitadoEntidad();
        equipoSolicitado.setDescripcionEquipo(dto.getDescripcionEquipo());
        equipoSolicitado.setCantidad(dto.getCantidad());
        equipoSolicitado.setEvaluacion(EvaluacionTecnicaMapper.toEntity(dto.getEvaluacion()));
        return equipoSolicitado;
    }

    public static List<EquipoSolicitadoDTO> toDTOList(List<EquipoSolicitadoEntidad> lista) {
        if (lista == null) {
            return null;
        }
        List<EquipoSolicitadoDTO> dtos = new ArrayList<>();
        for (EquipoSolicitadoEntidad equipoSolicitado : lista) {
            dtos.add(toDTO(equipoSolicitado));
        }
        return dtos;
    }

    public static List<EquipoSolicitadoEntidad> toEntityList(List<EquipoSolicitadoDTO> lista) {
        if (lista == null) {
            return null;
        }
        List<EquipoSolicitadoEntidad> entidades = new ArrayList<>();
        for (EquipoSolicitadoDTO dto : lista) {
            entidades.add(toEntity(dto));
        }
        return entidades;
    }
}
