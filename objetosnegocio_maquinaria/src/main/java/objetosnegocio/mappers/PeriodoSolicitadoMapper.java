package objetosnegocio.mappers;

import Entidades.PeriodoSolicitado;
import objetosdto.PeriodoSolicitadoDTO;

/**
 * Convierte entre PeriodoSolicitado y PeriodoSolicitadoDTO.
 */
public class PeriodoSolicitadoMapper {

    public static PeriodoSolicitadoDTO toDTO(PeriodoSolicitado periodoSolicitado) {
        if (periodoSolicitado == null) {
            return null;
        }
        PeriodoSolicitadoDTO dto = new PeriodoSolicitadoDTO();
        dto.setFechaInicio(periodoSolicitado.getFechaInicio());
        dto.setFechaFin(periodoSolicitado.getFechaFin());
        dto.setDiasRenta(periodoSolicitado.getDiasRenta());
        return dto;
    }

    public static PeriodoSolicitado toEntity(PeriodoSolicitadoDTO dto) {
        if (dto == null) {
            return null;
        }
        PeriodoSolicitado periodoSolicitado = new PeriodoSolicitado();
        periodoSolicitado.setFechaInicio(dto.getFechaInicio());
        periodoSolicitado.setFechaFin(dto.getFechaFin());
        periodoSolicitado.setDiasRenta(dto.getDiasRenta());
        return periodoSolicitado;
    }
}
