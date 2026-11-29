package objetosnegocio.mappers;

import Entidades.EquipoEntidad;
import objetosdto.EquipoDTO;

/**
 * Convierte entre EquipoEntidad y EquipoDTO.
 */
public class EquipoMapper {

    public static EquipoDTO toDTO(EquipoEntidad equipo) {
        if (equipo == null) {
            return null;
        }
        EquipoDTO dto = new EquipoDTO();
        dto.setIdEquipo(equipo.getIdEquipo());
        dto.setMarca(equipo.getMarca());
        dto.setModelo(equipo.getModelo());
        dto.setPotencia(equipo.getPotencia());
        dto.setPeso(equipo.getPeso());
        dto.setAnchoOperacion(equipo.getAnchoOperacion());
        dto.setProfundidadExcavacion(equipo.getProfundidadExcavacion());
        dto.setCostoDiario(equipo.getCostoDiario());
        dto.setAccesorios(AccesorioMapper.toDTOList(equipo.getAccesorios()));
        return dto;
    }

    public static EquipoEntidad toEntity(EquipoDTO dto) {
        if (dto == null) {
            return null;
        }
        EquipoEntidad equipo = new EquipoEntidad();
        equipo.setIdEquipo(dto.getIdEquipo());
        equipo.setMarca(dto.getMarca());
        equipo.setModelo(dto.getModelo());
        equipo.setPotencia(dto.getPotencia());
        equipo.setPeso(dto.getPeso());
        equipo.setAnchoOperacion(dto.getAnchoOperacion());
        equipo.setProfundidadExcavacion(dto.getProfundidadExcavacion());
        equipo.setCostoDiario(dto.getCostoDiario());
        equipo.setAccesorios(AccesorioMapper.toEntityList(dto.getAccesorios()));
        return equipo;
    }
}
