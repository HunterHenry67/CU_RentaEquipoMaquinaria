package Mappers;

import Entidades.SolicitudRentaEntidad;
import objetosdto.SolicitudRentaDTO;

/**
 * Conserva las operaciones del mapper de Enrique y usa el mapeo completo del modelo actual.
 */
public class SolicitudRentaMapper {

    public static SolicitudRentaEntidad aEntidad(SolicitudRentaDTO dto) {
        return objetosnegocio.mappers.SolicitudRentaMapper.toEntity(dto);
    }

    public static SolicitudRentaDTO aDTO(SolicitudRentaEntidad solicitud) {
        return objetosnegocio.mappers.SolicitudRentaMapper.toDTO(solicitud);
    }
}
