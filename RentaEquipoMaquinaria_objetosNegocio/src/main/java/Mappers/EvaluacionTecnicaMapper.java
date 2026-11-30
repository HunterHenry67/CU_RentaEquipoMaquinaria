package Mappers;

import Entidades.EvaluacionTecnicaEntidad;
import objetosdto.EvaluacionTecnicaDTO;

public class EvaluacionTecnicaMapper {

    public static EvaluacionTecnicaEntidad aEntidad(EvaluacionTecnicaDTO dto) {
        if (dto == null) {
            return null;
        }
        return new EvaluacionTecnicaEntidad(dto.getResultado(), dto.getMotivoIncumplimiento(),
                dto.getFechaEvaluacion(), EquipoMapper.aEntidad(dto.getRecomendado()),
                EquipoMapper.aEntidad(dto.getAlternativo()));
    }

    public static EvaluacionTecnicaDTO aDTO(EvaluacionTecnicaEntidad entidad) {
        if (entidad == null) {
            return null;
        }
        return new EvaluacionTecnicaDTO(entidad.resultado(), entidad.motivoIncumplimiento(),
                entidad.fechaEvaluacion(), EquipoMapper.aDTO(entidad.recomendado()),
                EquipoMapper.aDTO(entidad.alternativo()));
    }
}
