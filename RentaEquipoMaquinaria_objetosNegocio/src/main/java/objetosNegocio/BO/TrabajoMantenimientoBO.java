package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.TrabajoMantenimientoDTO;
import objetosNegocio.mappers.TrabajoMantenimientoMapper;

/**
 * Guarda el trabajo hecho a un daño dentro de un mantenimiento.
 */
public class TrabajoMantenimientoBO implements ITrabajoMantenimientoBO {

    private static TrabajoMantenimientoBO instance;
    private final IAlmacenTemporal almacen;

    private TrabajoMantenimientoBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    public static ITrabajoMantenimientoBO getInstance() {
        if (instance == null) {
            instance = new TrabajoMantenimientoBO();
        }
        return instance;
    }

    @Override
    public TrabajoMantenimientoDTO registrarTrabajo(TrabajoMantenimientoDTO trabajo) {
        return TrabajoMantenimientoMapper.aDTO(almacen.guardarTrabajo(TrabajoMantenimientoMapper.aEntidad(trabajo)));
    }
}
