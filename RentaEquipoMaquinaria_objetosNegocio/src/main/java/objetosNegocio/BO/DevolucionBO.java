package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.DevolucionDTO;
import objetosNegocio.mappers.DevolucionMapper;

public class DevolucionBO implements IDevolucionBO {

    private final IAlmacenTemporal almacen;

    public DevolucionBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    @Override
    public DevolucionDTO registrarDevolucion(DevolucionDTO devolucion) {
        if (devolucion == null) {
            return null;
        }
        return DevolucionMapper.aDTO(almacen.guardarDevolucion(DevolucionMapper.aEntidad(devolucion)));
    }
}
