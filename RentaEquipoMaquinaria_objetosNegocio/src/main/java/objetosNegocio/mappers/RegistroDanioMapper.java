package objetosNegocio.mappers;

import DTO_negocio.RegistroDanioDTO;
import dominio.RegistroDanioEntidad;

public final class RegistroDanioMapper {

    private RegistroDanioMapper() {
    }

    public static RegistroDanioDTO aDTO(RegistroDanioEntidad reporte) {
        return new RegistroDanioDTO(reporte.getIdRegistroDanio(), reporte.getIdUnidad(), reporte.getEstado());
    }

    public static RegistroDanioEntidad aEntidad(RegistroDanioDTO dto) {
        return new RegistroDanioEntidad(dto.getIdRegistroDanio(), dto.getIdUnidad(), dto.getEstado());
    }
}
