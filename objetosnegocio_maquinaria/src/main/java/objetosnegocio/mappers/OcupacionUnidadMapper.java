package objetosnegocio.mappers;

import Entidades.OcupacionUnidad;
import java.util.ArrayList;
import java.util.List;
import objetosdto.OcupacionUnidadDTO;

/**
 * Convierte entre OcupacionUnidad y OcupacionUnidadDTO.
 */
public class OcupacionUnidadMapper {

    public static OcupacionUnidadDTO toDTO(OcupacionUnidad ocupacionUnidad) {
        if (ocupacionUnidad == null) {
            return null;
        }
        OcupacionUnidadDTO dto = new OcupacionUnidadDTO();
        dto.setFechaInicio(ocupacionUnidad.getFechaInicio());
        dto.setFechaFin(ocupacionUnidad.getFechaFin());
        dto.setMotivoOcupacion(ocupacionUnidad.getMotivoOcupacion());
        dto.setEstadoOcupacion(ocupacionUnidad.getEstadoOcupacion());
        return dto;
    }

    public static OcupacionUnidad toEntity(OcupacionUnidadDTO dto) {
        if (dto == null) {
            return null;
        }
        OcupacionUnidad ocupacionUnidad = new OcupacionUnidad();
        ocupacionUnidad.setFechaInicio(dto.getFechaInicio());
        ocupacionUnidad.setFechaFin(dto.getFechaFin());
        ocupacionUnidad.setMotivoOcupacion(dto.getMotivoOcupacion());
        ocupacionUnidad.setEstadoOcupacion(dto.getEstadoOcupacion());
        return ocupacionUnidad;
    }

    public static List<OcupacionUnidadDTO> toDTOList(List<OcupacionUnidad> lista) {
        if (lista == null) {
            return null;
        }
        List<OcupacionUnidadDTO> dtos = new ArrayList<>();
        for (OcupacionUnidad ocupacionUnidad : lista) {
            dtos.add(toDTO(ocupacionUnidad));
        }
        return dtos;
    }

    public static List<OcupacionUnidad> toEntityList(List<OcupacionUnidadDTO> lista) {
        if (lista == null) {
            return null;
        }
        List<OcupacionUnidad> entidades = new ArrayList<>();
        for (OcupacionUnidadDTO dto : lista) {
            entidades.add(toEntity(dto));
        }
        return entidades;
    }
}
