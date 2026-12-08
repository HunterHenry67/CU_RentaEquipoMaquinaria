package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.TrabajoMantenimientoDTO;
import objetosNegocio.mappers.TrabajoMantenimientoMapper;

/**
 * Guarda el trabajo hecho a un daño dentro de un mantenimiento.
 */
public class TrabajoMantenimientoBO implements ITrabajoMantenimientoBO {

    private final IAlmacenTemporal almacen;

    public TrabajoMantenimientoBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    @Override
    public TrabajoMantenimientoDTO registrarTrabajo(TrabajoMantenimientoDTO trabajo) {
        return TrabajoMantenimientoMapper.aDTO(almacen.guardarTrabajo(TrabajoMantenimientoMapper.aEntidad(trabajo)));
    }
}
