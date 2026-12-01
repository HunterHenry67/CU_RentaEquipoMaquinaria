package objetosNegocio.mappers;

import dominio.RequerimientoTecnicoEntidad;
import DTO_negocio.RequerimientoTecnicoDTO;

public class RequerimientoTecnicoMapper {

    public static RequerimientoTecnicoEntidad aEntidad(RequerimientoTecnicoDTO dto) {
        if (dto == null) {
            return null;
        }
        return new RequerimientoTecnicoEntidad(dto.getCaracteristica(), dto.getValorRequerido(),
                dto.getUnidadMedida(), dto.getTipoLimite());
    }

    public static RequerimientoTecnicoDTO aDTO(RequerimientoTecnicoEntidad entidad) {
        if (entidad == null) {
            return null;
        }
        return new RequerimientoTecnicoDTO(entidad.caracteristica(), entidad.valorRequerido(),
                entidad.unidadMedida(), entidad.tipoLimite());
    }
}
