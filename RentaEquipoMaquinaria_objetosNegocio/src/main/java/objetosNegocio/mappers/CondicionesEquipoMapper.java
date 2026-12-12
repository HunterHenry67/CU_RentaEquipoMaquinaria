package objetosNegocio.mappers;

import DTO_negocio.CondicionesEquipoDTO;
import DTO_negocio.DañoDTO;
import DTO_negocio.RevisionAccesorioDTO;
import dominio.CondicionesEquipoEntidad;
import dominio.DañoEntidad;
import dominio.RevisionAccesorioEntidad;
import java.util.ArrayList;
import java.util.List;

public class CondicionesEquipoMapper {

    private CondicionesEquipoMapper() {
    }

    public static CondicionesEquipoEntidad aEntidad(CondicionesEquipoDTO dto) {
        if (dto == null) {
            return null;
        }
        CondicionesEquipoEntidad entidad = new CondicionesEquipoEntidad();
        entidad.setIdCondiciones(dto.getIdCondiciones());
        entidad.setNumeroEconomico(dto.getNumeroEconomico());
        entidad.setEstadoEstructura(dto.getEstadoEstructura());
        entidad.setEstadoSistemaHidraulico(dto.getEstadoSistemaHidraulico());
        entidad.setEstadoTrenRodaje(dto.getEstadoTrenRodaje());
        entidad.setEstadoMotor(dto.getEstadoMotor());
        entidad.setObservacion(dto.getObservacion());
        entidad.setFotos(dto.getFotos() == null ? new ArrayList<>() : new ArrayList<>(dto.getFotos()));
        List<DañoEntidad> daños = new ArrayList<>();
        if (dto.getDaños() != null) {
            for (DañoDTO daño : dto.getDaños()) {
                daños.add(new DañoEntidad(daño.getIdDaño(), daño.getPuntoRevision(), daño.getDescripcion(),
                        daño.getCostoEstimado(), daño.getResponsable()));
            }
        }
        entidad.setDaños(daños);
        List<RevisionAccesorioEntidad> revisiones = new ArrayList<>();
        if (dto.getRevisionesAccesorios() != null) {
            for (RevisionAccesorioDTO revision : dto.getRevisionesAccesorios()) {
                revisiones.add(new RevisionAccesorioEntidad(revision.getIdRevisionAccesorio(),
                        AccesorioMapper.aEntidad(revision.getAccesorio()), revision.getEstadoAccesorio(),
                        revision.getFechaCompromiso(), revision.getCostoReposicion()));
            }
        }
        entidad.setRevisionesAccesorios(revisiones);
        return entidad;
    }

    public static CondicionesEquipoDTO aDTO(CondicionesEquipoEntidad entidad) {
        if (entidad == null) {
            return null;
        }
        CondicionesEquipoDTO dto = new CondicionesEquipoDTO();
        dto.setIdCondiciones(entidad.getIdCondiciones());
        dto.setNumeroEconomico(entidad.getNumeroEconomico());
        dto.setEstadoEstructura(entidad.getEstadoEstructura());
        dto.setEstadoSistemaHidraulico(entidad.getEstadoSistemaHidraulico());
        dto.setEstadoTrenRodaje(entidad.getEstadoTrenRodaje());
        dto.setEstadoMotor(entidad.getEstadoMotor());
        dto.setObservacion(entidad.getObservacion());
        dto.setFotos(entidad.getFotos() == null ? new ArrayList<>() : new ArrayList<>(entidad.getFotos()));
        List<DañoDTO> daños = new ArrayList<>();
        if (entidad.getDaños() != null) {
            for (DañoEntidad daño : entidad.getDaños()) {
                daños.add(new DañoDTO(daño.getIdDaño(), daño.getPuntoRevision(), daño.getDescripcion(),
                        daño.getCostoEstimado(), daño.getResponsable()));
            }
        }
        dto.setDaños(daños);
        List<RevisionAccesorioDTO> revisiones = new ArrayList<>();
        if (entidad.getRevisionesAccesorios() != null) {
            for (RevisionAccesorioEntidad revision : entidad.getRevisionesAccesorios()) {
                revisiones.add(new RevisionAccesorioDTO(revision.getIdRevisionAccesorio(),
                        AccesorioMapper.aDTO(revision.getAccesorio()), revision.getEstadoAccesorio(),
                        revision.getFechaCompromiso(), revision.getCostoReposicion()));
            }
        }
        dto.setRevisionesAccesorios(revisiones);
        return dto;
    }
}
