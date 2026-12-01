/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.mappers;

import DTO_negocio.SolicitudRentaDTO;
import dominio.SolicitudRentaEntidad;

public class SolicitudRentaMapper {

    private SolicitudRentaMapper() {
    }

    public static SolicitudRentaEntidad aEntidad(SolicitudRentaDTO dto) {
        if (dto == null) {
            return null;
        }
        SolicitudRentaEntidad entidad = new SolicitudRentaEntidad();
        entidad.setIdSolicitud(dto.getIdSolicitud());
        entidad.setFolio(dto.getFolio());
        entidad.setFechaSolicitud(dto.getFechaSolicitud());
        entidad.setNombreObra(dto.getNombreObra());
        entidad.setDireccionObra(dto.getDireccionObra());
        entidad.setDescripcionActividad(dto.getDescripcionActividad());
        entidad.setCondicionesEspeciales(dto.getCondicionesEspeciales());
        entidad.setEstadoSolicitud(dto.getEstadoSolicitud());
        entidad.setCliente(ClienteMapper.aEntidad(dto.getCliente()));
        entidad.setPeriodo(PeriodoSolicitadoMapper.aEntidad(dto.getPeriodo()));
        entidad.setEquiposSolicitados(EquipoSolicitadoMapper.aEntidadLista(dto.getEquiposSolicitados()));
        entidad.setRequerimientos(RequerimientoTecnicoMapper.aEntidadLista(dto.getRequerimientos()));
        entidad.setRequisitos(RequisitoRentaMapper.aEntidadLista(dto.getRequisitos()));
        entidad.setUnidadSeleccionada(UnidadFisicaMapper.aEntidad(dto.getUnidad()));
        entidad.setAccesoriosAceptados(AccesorioMapper.aEntidadLista(dto.getAccesoriosAceptados()));
        return entidad;
    }

    public static SolicitudRentaDTO aDTO(SolicitudRentaEntidad entidad) {
        if (entidad == null) {
            return null;
        }
        SolicitudRentaDTO dto = new SolicitudRentaDTO();
        dto.setIdSolicitud(entidad.getIdSolicitud());
        dto.setFolio(entidad.getFolio());
        dto.setFechaSolicitud(entidad.getFechaSolicitud());
        dto.setNombreObra(entidad.getNombreObra());
        dto.setDireccionObra(entidad.getDireccionObra());
        dto.setDescripcionActividad(entidad.getDescripcionActividad());
        dto.setCondicionesEspeciales(entidad.getCondicionesEspeciales());
        dto.setEstadoSolicitud(entidad.getEstadoSolicitud());
        dto.setCliente(ClienteMapper.aDTO(entidad.getCliente()));
        dto.setPeriodo(PeriodoSolicitadoMapper.aDTO(entidad.getPeriodo()));
        dto.setEquiposSolicitados(EquipoSolicitadoMapper.aDTOLista(entidad.getEquiposSolicitados()));
        dto.setRequerimientos(RequerimientoTecnicoMapper.aDTOLista(entidad.getRequerimientos()));
        dto.setRequisitos(RequisitoRentaMapper.aDTOLista(entidad.getRequisitos()));
        dto.setUnidad(UnidadFisicaMapper.aDTO(entidad.getUnidadSeleccionada()));
        dto.setAccesoriosAceptados(AccesorioMapper.aDTOLista(entidad.getAccesoriosAceptados()));
        return dto;
    }
}
