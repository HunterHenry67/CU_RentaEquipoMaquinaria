package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.MantenimientoDTO;
import objetosNegocio.mappers.MantenimientoMapper;

/**
 * Guarda el mantenimiento de una unidad.
 */
public class MantenimientoBO implements IMantenimientoBO {

    private static MantenimientoBO instance;
    private final IAlmacenTemporal almacen;

    private MantenimientoBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    public static IMantenimientoBO getInstance() {
        if (instance == null) {
            instance = new MantenimientoBO();
        }
        return instance;
    }

    @Override
    public MantenimientoDTO registrarMantenimiento(MantenimientoDTO mantenimiento) {
        return MantenimientoMapper.aDTO(almacen.guardarMantenimiento(MantenimientoMapper.aEntidad(mantenimiento)));
    }
}
