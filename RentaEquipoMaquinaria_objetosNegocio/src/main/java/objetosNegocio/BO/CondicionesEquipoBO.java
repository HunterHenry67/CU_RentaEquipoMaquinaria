package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.CondicionesEquipoDTO;
import objetosNegocio.mappers.CondicionesEquipoMapper;

public class CondicionesEquipoBO implements ICondicionesEquipoBO {

    private final IAlmacenTemporal almacen;

    public CondicionesEquipoBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    @Override
    public CondicionesEquipoDTO registrarCondiciones(CondicionesEquipoDTO condiciones) {
        if (condiciones == null) {
            return null;
        }
        CondicionesEquipoDTO guardadas = CondicionesEquipoMapper.aDTO(
                almacen.guardarCondiciones(condiciones.getFolio(), CondicionesEquipoMapper.aEntidad(condiciones)));
        guardadas.setFolio(condiciones.getFolio());
        return guardadas;
    }
}
