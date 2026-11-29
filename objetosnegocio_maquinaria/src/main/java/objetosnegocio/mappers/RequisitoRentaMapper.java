package objetosnegocio.mappers;

import Entidades.RequisitoRenta;
import java.util.ArrayList;
import java.util.List;
import objetosdto.RequisitoRentaDTO;

/**
 * Convierte entre RequisitoRenta y RequisitoRentaDTO.
 */
public class RequisitoRentaMapper {

    public static RequisitoRentaDTO toDTO(RequisitoRenta requisitoRenta) {
        if (requisitoRenta == null) {
            return null;
        }
        RequisitoRentaDTO dto = new RequisitoRentaDTO();
        dto.setDescripcion(requisitoRenta.getDescripcion());
        dto.setEsObligatorio(requisitoRenta.getEsObligatorio());
        dto.setEstadoRequisito(requisitoRenta.getEstadoRequisito());
        dto.setMonto(requisitoRenta.getMonto());
        return dto;
    }

    public static RequisitoRenta toEntity(RequisitoRentaDTO dto) {
        if (dto == null) {
            return null;
        }
        RequisitoRenta requisitoRenta = new RequisitoRenta();
        requisitoRenta.setDescripcion(dto.getDescripcion());
        requisitoRenta.setEsObligatorio(dto.getEsObligatorio());
        requisitoRenta.setEstadoRequisito(dto.getEstadoRequisito());
        requisitoRenta.setMonto(dto.getMonto());
        return requisitoRenta;
    }

    public static List<RequisitoRentaDTO> toDTOList(List<RequisitoRenta> lista) {
        if (lista == null) {
            return null;
        }
        List<RequisitoRentaDTO> dtos = new ArrayList<>();
        for (RequisitoRenta requisitoRenta : lista) {
            dtos.add(toDTO(requisitoRenta));
        }
        return dtos;
    }

    public static List<RequisitoRenta> toEntityList(List<RequisitoRentaDTO> lista) {
        if (lista == null) {
            return null;
        }
        List<RequisitoRenta> entidades = new ArrayList<>();
        for (RequisitoRentaDTO dto : lista) {
            entidades.add(toEntity(dto));
        }
        return entidades;
    }
}
