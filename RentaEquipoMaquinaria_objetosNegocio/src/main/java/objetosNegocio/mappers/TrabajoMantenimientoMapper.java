package objetosNegocio.mappers;

import DTO_negocio.TrabajoMantenimientoDTO;
import dominio.TrabajoMantenimientoEntidad;

public final class TrabajoMantenimientoMapper {

    private TrabajoMantenimientoMapper() {
    }

    public static TrabajoMantenimientoDTO aDTO(TrabajoMantenimientoEntidad trabajo) {
        return new TrabajoMantenimientoDTO(trabajo.getIdTrabajo(), trabajo.getIdMantenimiento(), trabajo.getIdDano(),
                trabajo.getTrabajoRealizado(), trabajo.getResultado());
    }

    public static TrabajoMantenimientoEntidad aEntidad(TrabajoMantenimientoDTO dto) {
        return new TrabajoMantenimientoEntidad(dto.getIdTrabajo(), dto.getIdMantenimiento(), dto.getIdDano(),
                dto.getTrabajoRealizado(), dto.getResultado());
    }
}
