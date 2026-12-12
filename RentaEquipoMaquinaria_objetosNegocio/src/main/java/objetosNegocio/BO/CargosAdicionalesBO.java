package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.CargosAdicionalesDTO;
import objetosNegocio.mappers.CargosAdicionalesMapper;

public class CargosAdicionalesBO implements ICargosAdicionalesBO {

    private final IAlmacenTemporal almacen;

    public CargosAdicionalesBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    @Override
    public boolean registrarCargos(CargosAdicionalesDTO cargos) {
        return cargos != null
                && almacen.guardarCargos(cargos.getFolio(), CargosAdicionalesMapper.aEntidad(cargos)) != null;
    }
}
