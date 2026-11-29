package objetosnegocio.mappers;

import Entidades.SolicitudRentaEntidad;
import objetosdto.SolicitudRentaDTO;

/**
 * Convierte entre SolicitudRentaEntidad y SolicitudRentaDTO.
 */
public class SolicitudRentaMapper {

    public static SolicitudRentaDTO toDTO(SolicitudRentaEntidad solicitudRenta) {
        if (solicitudRenta == null) {
            return null;
        }
        SolicitudRentaDTO dto = new SolicitudRentaDTO();
        dto.setIdSolicitud(solicitudRenta.getIdSolicitud());
        dto.setFolio(solicitudRenta.getFolio());
        dto.setFechaSolicitud(solicitudRenta.getFechaSolicitud());
        dto.setNombreObra(solicitudRenta.getNombreObra());
        dto.setDireccionObra(solicitudRenta.getDireccionObra());
        dto.setDescripcionActividad(solicitudRenta.getDescripcionActividad());
        dto.setCondicionesEspeciales(solicitudRenta.getCondicionesEspeciales());
        dto.setEstadoSolicitud(solicitudRenta.getEstadoSolicitud());
        dto.setMotivoCancelacion(solicitudRenta.getMotivoCancelacion());
        dto.setCliente(ClienteMapper.toDTO(solicitudRenta.getCliente()));
        dto.setPeriodo(PeriodoSolicitadoMapper.toDTO(solicitudRenta.getPeriodo()));
        dto.setEquiposSolicitados(EquipoSolicitadoMapper.toDTOList(solicitudRenta.getEquiposSolicitados()));
        dto.setRequerimientos(RequerimientoTecnicoMapper.toDTOList(solicitudRenta.getRequerimientos()));
        dto.setRequisitos(RequisitoRentaMapper.toDTOList(solicitudRenta.getRequisitos()));
        dto.setUnidadSeleccionada(UnidadFisicaMapper.toDTO(solicitudRenta.getUnidadSeleccionada()));
        return dto;
    }

    public static SolicitudRentaEntidad toEntity(SolicitudRentaDTO dto) {
        if (dto == null) {
            return null;
        }
        SolicitudRentaEntidad solicitudRenta = new SolicitudRentaEntidad();
        solicitudRenta.setIdSolicitud(dto.getIdSolicitud());
        solicitudRenta.setFolio(dto.getFolio());
        solicitudRenta.setFechaSolicitud(dto.getFechaSolicitud());
        solicitudRenta.setNombreObra(dto.getNombreObra());
        solicitudRenta.setDireccionObra(dto.getDireccionObra());
        solicitudRenta.setDescripcionActividad(dto.getDescripcionActividad());
        solicitudRenta.setCondicionesEspeciales(dto.getCondicionesEspeciales());
        solicitudRenta.setEstadoSolicitud(dto.getEstadoSolicitud());
        solicitudRenta.setMotivoCancelacion(dto.getMotivoCancelacion());
        solicitudRenta.setCliente(ClienteMapper.toEntity(dto.getCliente()));
        solicitudRenta.setPeriodo(PeriodoSolicitadoMapper.toEntity(dto.getPeriodo()));
        solicitudRenta.setEquiposSolicitados(EquipoSolicitadoMapper.toEntityList(dto.getEquiposSolicitados()));
        solicitudRenta.setRequerimientos(RequerimientoTecnicoMapper.toEntityList(dto.getRequerimientos()));
        solicitudRenta.setRequisitos(RequisitoRentaMapper.toEntityList(dto.getRequisitos()));
        solicitudRenta.setUnidadSeleccionada(UnidadFisicaMapper.toEntity(dto.getUnidadSeleccionada()));
        return solicitudRenta;
    }
}
