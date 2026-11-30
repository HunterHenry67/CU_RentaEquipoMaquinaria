package objetosnegocio.mappers;

import Entidades.EvaluacionTecnica;
import objetosdto.EvaluacionTecnicaDTO;

/**
 * Convierte entre EvaluacionTecnica y EvaluacionTecnicaDTO.
 */
public class EvaluacionTecnicaMapper {

    public static EvaluacionTecnicaDTO toDTO(EvaluacionTecnica evaluacionTecnica) {
        if (evaluacionTecnica == null) {
            return null;
        }
        EvaluacionTecnicaDTO dto = new EvaluacionTecnicaDTO();
        dto.setResultado(evaluacionTecnica.getResultado());
        dto.setMotivoIncumplimiento(evaluacionTecnica.getMotivoIncumplimiento());
        dto.setFechaEvaluacion(evaluacionTecnica.getFechaEvaluacion());
        dto.setRecomendado(EquipoMapper.toDTO(evaluacionTecnica.getRecomendado()));
        dto.setAlternativo(EquipoMapper.toDTO(evaluacionTecnica.getAlternativo()));
        return dto;
    }

    public static EvaluacionTecnica toEntity(EvaluacionTecnicaDTO dto) {
        if (dto == null) {
            return null;
        }
        EvaluacionTecnica evaluacionTecnica = new EvaluacionTecnica();
        evaluacionTecnica.setResultado(dto.getResultado());
        evaluacionTecnica.setMotivoIncumplimiento(dto.getMotivoIncumplimiento());
        evaluacionTecnica.setFechaEvaluacion(dto.getFechaEvaluacion());
        evaluacionTecnica.setRecomendado(EquipoMapper.toEntity(dto.getRecomendado()));
        evaluacionTecnica.setAlternativo(EquipoMapper.toEntity(dto.getAlternativo()));
        return evaluacionTecnica;
    }
}
