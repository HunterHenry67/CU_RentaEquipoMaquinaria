package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.DetalleDanioDTO;
import dominio.DetalleDanioEntidad;
import java.util.List;
import objetosNegocio.mappers.DetalleDanioMapper;

/**
 * Daños reportados de una unidad y su atención.
 */
public class DetalleDanioBO implements IDetalleDanioBO {

    private final IAlmacenTemporal almacen;

    public DetalleDanioBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    @Override
    public List<DetalleDanioDTO> consultarDanos(Long idUnidad) {
        return DetalleDanioMapper.aDTOLista(almacen.consultarDanos(idUnidad));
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
