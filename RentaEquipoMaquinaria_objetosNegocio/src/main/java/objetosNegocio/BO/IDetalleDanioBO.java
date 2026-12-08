package objetosNegocio.BO;

import DTO_negocio.DetalleDanioDTO;
import java.util.List;

public interface IDetalleDanioBO {

    List<DetalleDanioDTO> consultarDanos(Long idUnidad);

    DetalleDanioDTO actualizarAtencion(Long idDano, String resultado);
}
