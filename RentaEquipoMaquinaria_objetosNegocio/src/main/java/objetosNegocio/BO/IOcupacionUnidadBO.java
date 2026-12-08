package objetosNegocio.BO;

import DTO_negocio.OcupacionUnidadDTO;
import java.util.List;

public interface IOcupacionUnidadBO {

    List<OcupacionUnidadDTO> consultarOcupaciones(Long idUnidad);
}
