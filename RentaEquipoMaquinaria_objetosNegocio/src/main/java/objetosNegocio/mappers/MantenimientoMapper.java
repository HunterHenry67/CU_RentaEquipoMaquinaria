package objetosNegocio.mappers;

import DTO_negocio.MantenimientoDTO;
import dominio.MantenimientoEntidad;
import java.util.List;

public final class MantenimientoMapper {

    private MantenimientoMapper() {
    }

    public static MantenimientoDTO aDTO(MantenimientoEntidad mantenimiento) {
        return new MantenimientoDTO(mantenimiento.getIdMantenimiento(), mantenimiento.getIdUnidad(),
                mantenimiento.getTipoMantenimiento(), mantenimiento.getFechaRealizacion(), mantenimiento.getObservaciones(),
                List.of(), null, null, null);
    }

    public static MantenimientoEntidad aEntidad(MantenimientoDTO dto) {
        return new MantenimientoEntidad(dto.getIdMantenimiento(), dto.getIdUnidad(), dto.getTipoMantenimiento(),
                dto.getFechaRealizacion(), dto.getObservaciones());
    }
}
