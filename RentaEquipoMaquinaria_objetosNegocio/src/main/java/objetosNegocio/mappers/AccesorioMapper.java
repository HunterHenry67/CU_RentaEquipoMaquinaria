package objetosNegocio.mappers;

import dominio.AccesorioEntidad;
import DTO_negocio.AccesorioDTO;

public class AccesorioMapper {

    public static AccesorioEntidad aEntidad(AccesorioDTO dto) {
        if (dto == null) {
            return null;
        }
        return new AccesorioEntidad(dto.getIdAccesorio(), dto.getNombre(), dto.getTipo(),
                dto.getCostoRenta(), dto.getEsObligatorio());
    }

    public static AccesorioDTO aDTO(AccesorioEntidad entidad) {
        if (entidad == null) {
            return null;
        }
        return new AccesorioDTO(entidad.getIdAccesorio(), entidad.getNombre(), entidad.getTipo(),
                entidad.getCostoRenta(), entidad.getEsObligatorio());
    }
}
