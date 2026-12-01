/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.mappers;

import dominio.EquipoSolicitadoEntidad;
import dominio.PeriodoSolicitadoEntidad;
import dominio.RequerimientoTecnicoEntidad;
import dominio.RequisitosRentaEntidad;
import dominio.SolicitudRentaEntidad;
import java.util.ArrayList;
import java.util.List;
import DTO_negocio.EquipoSolicitadoDTO;
import DTO_negocio.PeriodoSolicitadoDTO;
import DTO_negocio.RequerimientoTecnicoDTO;
import DTO_negocio.RequisitoRentaDTO;
import DTO_negocio.SolicitudRentaDTO;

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
            PeriodoSolicitadoEntidad periodo = new PeriodoSolicitadoEntidad();
            periodo.setFechaInicio(dto.getPeriodo().getFechaInicio());
            periodo.setFechaFin(dto.getPeriodo().getFechaFin());
            periodo.setDiasRenta(dto.getPeriodo().getDiasRenta());
            entidad.setPeriodo(periodo);
        }
        List<EquipoSolicitadoEntidad> equipos = new ArrayList<>();
        if (dto.getEquiposSolicitados() != null) {
            for (EquipoSolicitadoDTO equipo : dto.getEquiposSolicitados()) {
                EquipoSolicitadoEntidad equipoEntidad = new EquipoSolicitadoEntidad();
                equipoEntidad.setDescripcionEquipo(equipo.getDescripcionEquipo());
                equipoEntidad.setCantidad(equipo.getCantidad());
                equipoEntidad.setEvaluacion(EvaluacionTecnicaMapper.aEntidad(equipo.getEvaluacion()));
                equipos.add(equipoEntidad);
            }
        }
        entidad.setEquiposSolicitados(equipos);
        List<RequerimientoTecnicoEntidad> requerimientos = new ArrayList<>();
        if (dto.getRequerimientos() != null) {
            for (RequerimientoTecnicoDTO requerimiento : dto.getRequerimientos()) {
                requerimientos.add(RequerimientoTecnicoMapper.aEntidad(requerimiento));
            }
        }
        entidad.setRequerimientos(requerimientos);
        List<RequisitosRentaEntidad> requisitos = new ArrayList<>();
        if (dto.getRequisitos() != null) {
            for (RequisitoRentaDTO requisito : dto.getRequisitos()) {
                RequisitosRentaEntidad requisitoEntidad = new RequisitosRentaEntidad();
                requisitoEntidad.setDescripcion(requisito.getDescripcion());
                requisitoEntidad.setEsObligatorio(requisito.getEsObligatorio());
                requisitoEntidad.setEstadoRequisito(requisito.getEstadoRequisito());
                requisitoEntidad.setMonto(requisito.getMonto());
                requisitos.add(requisitoEntidad);
            }
        }
        entidad.setRequisitos(requisitos);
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
        if (solicitudRenta.getPeriodo() != null) {
            periodo.setFechaInicio(solicitudRenta.getPeriodo().getFechaInicio());
            periodo.setFechaFin(solicitudRenta.getPeriodo().getFechaFin());
            periodo.setDiasRenta(solicitudRenta.getPeriodo().getDiasRenta());
        }
        dto.setPeriodo(periodo);
        List<EquipoSolicitadoDTO> equipos = new ArrayList<>();
        if (solicitudRenta.getEquiposSolicitados() != null) {
            for (EquipoSolicitadoEntidad equipoEntidad : solicitudRenta.getEquiposSolicitados()) {
                EquipoSolicitadoDTO equipo = new EquipoSolicitadoDTO();
                equipo.setDescripcionEquipo(equipoEntidad.getDescripcionEquipo());
                equipo.setCantidad(equipoEntidad.getCantidad());
                equipo.setEvaluacion(EvaluacionTecnicaMapper.aDTO(equipoEntidad.getEvaluacion()));
                equipos.add(equipo);
            }
        }
        dto.setEquiposSolicitados(equipos);
        List<RequerimientoTecnicoDTO> requerimientos = new ArrayList<>();
        if (solicitudRenta.getRequerimientos() != null) {
            for (RequerimientoTecnicoEntidad requerimiento : solicitudRenta.getRequerimientos()) {
                requerimientos.add(RequerimientoTecnicoMapper.aDTO(requerimiento));
            }
        }
        dto.setRequerimientos(requerimientos);
        List<RequisitoRentaDTO> requisitos = new ArrayList<>();
        if (solicitudRenta.getRequisitos() != null) {
            for (RequisitosRentaEntidad requisitoEntidad : solicitudRenta.getRequisitos()) {
                RequisitoRentaDTO requisito = new RequisitoRentaDTO();
                requisito.setDescripcion(requisitoEntidad.getDescripcion());
                requisito.setEsObligatorio(requisitoEntidad.getEsObligatorio());
                requisito.setEstadoRequisito(requisitoEntidad.getEstadoRequisito());
                requisito.setMonto(requisitoEntidad.getMonto());
                requisitos.add(requisito);
            }
        }
        dto.setRequisitos(requisitos);
        return dto;
      
    }
}
