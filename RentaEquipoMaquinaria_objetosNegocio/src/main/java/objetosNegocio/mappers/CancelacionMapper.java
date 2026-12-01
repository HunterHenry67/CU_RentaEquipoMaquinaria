/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.mappers;

import DTO_negocio.CancelacionDTO;
import dominio.CancelacionEntidad;

public class CancelacionMapper {

    private CancelacionMapper() {
    }

    public static CancelacionEntidad aEntidad(CancelacionDTO dto) {
        if (dto == null) {
            return null;
        }
        CancelacionEntidad entidad = new CancelacionEntidad();
        entidad.setFolio(dto.getFolioSolicitud());
        entidad.setMotivo(dto.getMotivo());
        entidad.setFechaCancelacion(dto.getFechaCancelacion());
        return entidad;
    }

    public static CancelacionDTO aDTO(CancelacionEntidad entidad) {
        if (entidad == null) {
            return null;
        }
        return new CancelacionDTO(entidad.getFolio(), entidad.getMotivo(), entidad.getFechaCancelacion());
    }
}
