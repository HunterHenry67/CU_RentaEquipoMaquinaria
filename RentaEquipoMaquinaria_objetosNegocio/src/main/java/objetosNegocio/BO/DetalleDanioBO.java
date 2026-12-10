package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.DetalleDanioDTO;
import dominio.DetalleDanioEntidad;
import dominio.RegistroDanioEntidad;
import java.util.ArrayList;
import java.util.List;
import objetosNegocio.mappers.DetalleDanioMapper;

/**
 * Daños del reporte de daños de una unidad y su atención.
 */
public class DetalleDanioBO implements IDetalleDanioBO {

    private static DetalleDanioBO instance;
    private final IAlmacenTemporal almacen;

    private DetalleDanioBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    public static IDetalleDanioBO getInstance() {
        if (instance == null) {
            instance = new DetalleDanioBO();
        }
        return instance;
    }

    @Override
    public List<DetalleDanioDTO> consultarDanos(Long idUnidad) {
        RegistroDanioEntidad reporte = almacen.consultarReporte(idUnidad);
        if (reporte == null) {
            return new ArrayList<>();
        }
        return DetalleDanioMapper.aDTOLista(almacen.consultarDanos(reporte.getIdRegistroDanio()));
    }

    @Override
    public DetalleDanioDTO actualizarAtencion(Long idDano, String resultado) {
        DetalleDanioEntidad dano = almacen.buscarDano(idDano);
        if (dano == null) {
            throw new IllegalArgumentException("No existe el daño " + idDano + ".");
        }
        dano.setAtendido("Atendido".equals(resultado));
        return DetalleDanioMapper.aDTO(almacen.actualizarDano(dano));
    }
}
