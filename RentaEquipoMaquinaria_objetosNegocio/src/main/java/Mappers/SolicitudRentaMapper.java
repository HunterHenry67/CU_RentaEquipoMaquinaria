/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import Entidades.EquipoSolicitadoEntidad;
import Entidades.SolicitudRentaEntidad;
import java.util.ArrayList;
import java.util.List;
import objetosdto.EquipoSolicitadoDTO;
import objetosdto.PeriodoSolicitadoDTO;
import objetosdto.SolicitudRentaDTO;

/**
 *
 * @author BALAMRUSH
 */
public class SolicitudRentaMapper {
    
    public static SolicitudRentaEntidad aEntidad(SolicitudRentaDTO dto){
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
        entidad.setMotivoCancelacion(dto.getMotivoCancelacion());
        entidad.setCliente(ClienteMapper.aEntidad(dto.getCliente()));
        if (dto.getPeriodo() != null) {
            entidad.setFechaInicio(dto.getPeriodo().getFechaInicio());
            entidad.setFechaFin(dto.getPeriodo().getFechaFin());
            entidad.setDiasRenta(dto.getPeriodo().getDiasRenta());
        }
        List<EquipoSolicitadoEntidad> equipos = new ArrayList<>();
        if (dto.getEquiposSolicitados() != null) {
            for (EquipoSolicitadoDTO equipo : dto.getEquiposSolicitados()) {
                EquipoSolicitadoEntidad equipoEntidad = new EquipoSolicitadoEntidad();
                equipoEntidad.setDescripcionEquipo(equipo.getDescripcionEquipo());
                equipoEntidad.setCantidad(equipo.getCantidad());
                equipos.add(equipoEntidad);
            }
        }
        entidad.setEquiposSolicitados(equipos);
        return entidad;
    }
    
    public static SolicitudRentaDTO aDTO(SolicitudRentaEntidad solicitudRenta){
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
        dto.setCliente(ClienteMapper.aDTO(solicitudRenta.getCliente()));
        PeriodoSolicitadoDTO periodo = new PeriodoSolicitadoDTO();
        periodo.setFechaInicio(solicitudRenta.getFechaInicio());
        periodo.setFechaFin(solicitudRenta.getFechaFin());
        periodo.setDiasRenta(solicitudRenta.getDiasRenta());
        dto.setPeriodo(periodo);
        List<EquipoSolicitadoDTO> equipos = new ArrayList<>();
        if (solicitudRenta.getEquiposSolicitados() != null) {
            for (EquipoSolicitadoEntidad equipoEntidad : solicitudRenta.getEquiposSolicitados()) {
                EquipoSolicitadoDTO equipo = new EquipoSolicitadoDTO();
                equipo.setDescripcionEquipo(equipoEntidad.getDescripcionEquipo());
                equipo.setCantidad(equipoEntidad.getCantidad());
                equipos.add(equipo);
            }
        }
        dto.setEquiposSolicitados(equipos);
        return dto;
      
    }
}
