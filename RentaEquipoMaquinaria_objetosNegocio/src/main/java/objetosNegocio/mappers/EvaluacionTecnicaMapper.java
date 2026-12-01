/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.mappers;

import DTO_negocio.EvaluacionTecnicaDTO;
import dominio.EvaluacionTecnicaEntidad;

public class EvaluacionTecnicaMapper {

    private EvaluacionTecnicaMapper() {
    }

    public static EvaluacionTecnicaEntidad aEntidad(EvaluacionTecnicaDTO dto) {
        if (dto == null) {
            return null;
        }
        return new EvaluacionTecnicaEntidad(dto.getResultado(), dto.getMotivoIncumplimiento(), dto.getFechaEvaluacion(),
                EquipoMapper.aEntidad(dto.getRecomendado()), EquipoMapper.aEntidad(dto.getAlternativo()));
    }

    public static EvaluacionTecnicaDTO aDTO(String folio, EvaluacionTecnicaEntidad entidad) {
        if (entidad == null) {
            return null;
        }
        EvaluacionTecnicaDTO dto = new EvaluacionTecnicaDTO();
        dto.setFolioSolicitud(folio);
        dto.setResultado(entidad.resultado());
        dto.setMotivoIncumplimiento(entidad.motivoIncumplimiento());
        dto.setFechaEvaluacion(entidad.fechaEvaluacion());
        dto.setRecomendado(EquipoMapper.aDTO(entidad.recomendado()));
        dto.setAlternativo(EquipoMapper.aDTO(entidad.alternativo()));
        return dto;
    }
}
