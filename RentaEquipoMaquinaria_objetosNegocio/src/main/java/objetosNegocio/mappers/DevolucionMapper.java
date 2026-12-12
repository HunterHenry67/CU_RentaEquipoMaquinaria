package objetosNegocio.mappers;

import DTO_negocio.DevolucionDTO;
import dominio.DevolucionEntidad;

public class DevolucionMapper {

    private DevolucionMapper() {
    }

    public static DevolucionEntidad aEntidad(DevolucionDTO dto) {
        if (dto == null) {
            return null;
        }
        DevolucionEntidad entidad = new DevolucionEntidad();
        entidad.setIdDevolucion(dto.getIdDevolucion());
        entidad.setFolio(dto.getFolio());
        entidad.setFechaDevolucion(dto.getFechaDevolucion());
        entidad.setHoraDevolucion(dto.getHoraDevolucion());
        entidad.setDiasRetraso(dto.getDiasRetraso());
        entidad.setEstadoDevolucion(dto.getEstadoDevolucion());
        entidad.setEstadoPago(dto.getEstadoPago());
        entidad.setContratacion(ContratacionRentaMapper.aEntidad(dto.getFolio(), dto.getContratacion()));
        return entidad;
    }

    public static DevolucionDTO aDTO(DevolucionEntidad entidad) {
        if (entidad == null) {
            return null;
        }
        return new DevolucionDTO(entidad.getIdDevolucion(), entidad.getFolio(), entidad.getFechaDevolucion(),
                entidad.getHoraDevolucion(), entidad.getDiasRetraso(), entidad.getEstadoDevolucion(), entidad.getEstadoPago(),
                ContratacionRentaMapper.aDTO(entidad.getContratacion()));
    }
}
