package objetosNegocio.mappers;

import DTO_negocio.DetalleDanioDTO;
import dominio.DetalleDanioEntidad;
import java.util.List;

public final class DetalleDanioMapper {

    private DetalleDanioMapper() {
    }

    public static DetalleDanioDTO aDTO(DetalleDanioEntidad dano) {
        return new DetalleDanioDTO(dano.getIdDano(), dano.getDescripcion(), dano.getGravedad(), dano.getAtendido());
    }

    public static DetalleDanioEntidad aEntidad(DetalleDanioDTO dto, Long idRegistroDanio) {
        return new DetalleDanioEntidad(dto.getIdDano(), idRegistroDanio, dto.getDescripcion(), dto.getGravedad(),
                dto.getAtendido());
    }

    public static List<DetalleDanioDTO> aDTOLista(List<DetalleDanioEntidad> danos) {
        return danos.stream().map(DetalleDanioMapper::aDTO).toList();
    }
}
