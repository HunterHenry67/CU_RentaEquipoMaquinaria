package objetosnegocio.mappers;

import Entidades.UnidadFisica;
import objetosdto.UnidadFisicaDTO;

/**
 * Convierte entre UnidadFisica y UnidadFisicaDTO.
 */
public class UnidadFisicaMapper {

    public static UnidadFisicaDTO toDTO(UnidadFisica unidadFisica) {
        if (unidadFisica == null) {
            return null;
        }
        UnidadFisicaDTO dto = new UnidadFisicaDTO();
        dto.setIdUnidad(unidadFisica.getIdUnidad());
        dto.setNumeroEconomico(unidadFisica.getNumeroEconomico());
        dto.setEstadoUnidad(unidadFisica.getEstadoUnidad());
        dto.setUbicacion(unidadFisica.getUbicacion());
        dto.setHorasUso(unidadFisica.getHorasUso());
        dto.setOcupaciones(OcupacionUnidadMapper.toDTOList(unidadFisica.getOcupaciones()));
        return dto;
    }

    public static UnidadFisica toEntity(UnidadFisicaDTO dto) {
        if (dto == null) {
            return null;
        }
        UnidadFisica unidadFisica = new UnidadFisica();
        unidadFisica.setIdUnidad(dto.getIdUnidad());
        unidadFisica.setNumeroEconomico(dto.getNumeroEconomico());
        unidadFisica.setEstadoUnidad(dto.getEstadoUnidad());
        unidadFisica.setUbicacion(dto.getUbicacion());
        unidadFisica.setHorasUso(dto.getHorasUso());
        unidadFisica.setOcupaciones(OcupacionUnidadMapper.toEntityList(dto.getOcupaciones()));
        return unidadFisica;
    }
}
