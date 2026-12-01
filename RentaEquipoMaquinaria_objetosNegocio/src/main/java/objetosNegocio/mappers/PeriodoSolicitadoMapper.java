/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.mappers;

import DTO_negocio.PeriodoSolicitadoDTO;
import dominio.PeriodoSolicitadoEntidad;

public class PeriodoSolicitadoMapper {

    private PeriodoSolicitadoMapper() {
    }

    public static PeriodoSolicitadoEntidad aEntidad(PeriodoSolicitadoDTO dto) {
        if (dto == null) {
            return null;
        }
        PeriodoSolicitadoEntidad entidad = new PeriodoSolicitadoEntidad();
        entidad.setFechaInicio(dto.getFechaInicio());
        entidad.setFechaFin(dto.getFechaFin());
        entidad.setDiasRenta(dto.getDiasRenta());
        return entidad;
    }

    public static PeriodoSolicitadoDTO aDTO(PeriodoSolicitadoEntidad entidad) {
        if (entidad == null) {
            return null;
        }
        PeriodoSolicitadoDTO dto = new PeriodoSolicitadoDTO();
        dto.setFechaInicio(entidad.getFechaInicio());
        dto.setFechaFin(entidad.getFechaFin());
        dto.setDiasRenta(entidad.getDiasRenta());
        return dto;
    }
}
