package objetosNegocio.BO;

import DTO_negocio.RegistroDanioDTO;

public interface IRegistroDanioBO {

    RegistroDanioDTO consultarReporte(Long idUnidad);

    RegistroDanioDTO actualizarEstado(Long idRegistroDanio, String estado);
}
