package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.MantenimientoDTO;
import objetosNegocio.mappers.MantenimientoMapper;

/**
 * Guarda el mantenimiento de una unidad.
 */
public class MantenimientoBO implements IMantenimientoBO {

    private final IAlmacenTemporal almacen;

    public MantenimientoBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    @Override
    public MantenimientoDTO registrarMantenimiento(MantenimientoDTO mantenimiento) {
        return MantenimientoMapper.aDTO(almacen.guardarMantenimiento(MantenimientoMapper.aEntidad(mantenimiento)));
    }
}
