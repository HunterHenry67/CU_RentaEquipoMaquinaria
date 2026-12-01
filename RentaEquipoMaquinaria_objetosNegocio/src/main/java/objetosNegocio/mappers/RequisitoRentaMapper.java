/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.mappers;

import DTO_negocio.RequisitoRentaDTO;
import dominio.RequisitosRentaEntidad;
import java.util.ArrayList;
import java.util.List;

public class RequisitoRentaMapper {

    private RequisitoRentaMapper() {
    }

    public static RequisitosRentaEntidad aEntidad(RequisitoRentaDTO dto) {
        if (dto == null) {
            return null;
        }
        RequisitosRentaEntidad entidad = new RequisitosRentaEntidad();
        entidad.setDescripcion(dto.getDescripcion());
        entidad.setEsObligatorio(dto.getEsObligatorio());
        entidad.setEstadoRequisito(dto.getEstadoRequisito());
        entidad.setMonto(dto.getMonto());
        return entidad;
    }

    public static RequisitoRentaDTO aDTO(RequisitosRentaEntidad entidad) {
        if (entidad == null) {
            return null;
        }
        RequisitoRentaDTO dto = new RequisitoRentaDTO();
        dto.setDescripcion(entidad.getDescripcion());
        dto.setEsObligatorio(entidad.getEsObligatorio());
        dto.setEstadoRequisito(entidad.getEstadoRequisito());
        dto.setMonto(entidad.getMonto());
        return dto;
    }

    public static List<RequisitoRentaDTO> aDTOLista(List<RequisitosRentaEntidad> requisitos) {
        List<RequisitoRentaDTO> lista = new ArrayList<>();
        if (requisitos != null) {
            for (RequisitosRentaEntidad entidad : requisitos) {
                lista.add(aDTO(entidad));
            }
        }
        return lista;
    }

    public static List<RequisitosRentaEntidad> aEntidadLista(List<RequisitoRentaDTO> dtos) {
        List<RequisitosRentaEntidad> lista = new ArrayList<>();
        if (dtos != null) {
            for (RequisitoRentaDTO dto : dtos) {
                lista.add(aEntidad(dto));
            }
        }
        return lista;
    }
}
