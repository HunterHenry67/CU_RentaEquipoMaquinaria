package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.RegistroDanioDTO;
import dominio.RegistroDanioEntidad;
import objetosNegocio.mappers.RegistroDanioMapper;

/**
 * Reporte de daños de una unidad y su estado.
 */
public class RegistroDanioBO implements IRegistroDanioBO {

    private static RegistroDanioBO instance;
    private final IAlmacenTemporal almacen;

    private RegistroDanioBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    public static IRegistroDanioBO getInstance() {
        if (instance == null) {
            instance = new RegistroDanioBO();
        }
        return instance;
    }

    @Override
    public RegistroDanioDTO consultarReporte(Long idUnidad) {
        RegistroDanioEntidad reporte = almacen.consultarReporte(idUnidad);
        return reporte == null ? null : RegistroDanioMapper.aDTO(reporte);
    }

    @Override
    public RegistroDanioDTO actualizarEstado(Long idRegistroDanio, String estado) {
        RegistroDanioEntidad cambio = new RegistroDanioEntidad(idRegistroDanio, null, estado);
        return RegistroDanioMapper.aDTO(almacen.actualizarReporte(cambio));
    }
}
