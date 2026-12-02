/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import Entidades.AccesorioEntidad;
import Entidades.ContratacionRentaEntidad;
import java.util.ArrayList;
import java.util.List;
import objetosdto.AccesorioDTO;
import objetosdto.ContratacionRentaDTO;

/**
 *
 * @author BALAMRUSH
 */
public class ContratacionRentaMapper {
    
    public static ContratacionRentaDTO aDTO(ContratacionRentaEntidad contratacion){
        if(contratacion == null){
            return null;
        }
        ContratacionRentaDTO dto =  new ContratacionRentaDTO();
        dto.setIdContratacion(contratacion.getIdContratacion());
        dto.setFolioSolicitud(contratacion.getFolioSolicitud());
        dto.setFechaFormalizacion(contratacion.getFechaFormalizacion());
        dto.setFechaInicio(contratacion.getFechaInicio());
        dto.setFechaFin(contratacion.getFechaFin());
        dto.setTarifaAcordada(contratacion.getTarifaAcordada());
        dto.setDepositoGarantia(contratacion.getDepositoGarantia());
        dto.setEstado(contratacion.getEstado());
        dto.setCondicionesAcordadas(contratacion.getCondicionesAcordadas());
        dto.setCliente(ClienteMapper.aDTO(contratacion.getCliente()));
        dto.setUnidad(UnidadFisicaMapper.aDTO(contratacion.getUnidad()));
        dto.setAccesorios(AccesorioMapper.aDTOLista(contratacion.getAccesorios()));
        dto.setOrdenEntrega(OrdenEntregaMapper.aDTO(contratacion.getOrdenEntrega()));
        return dto;
    }
    
    public static ContratacionRentaEntidad aEntidad(ContratacionRentaDTO dto){
        if(dto == null){
            return null;
        }
        ContratacionRentaEntidad entidad = new ContratacionRentaEntidad();
        entidad.setIdContratacion(dto.getIdContratacion());
        entidad.setFolioSolicitud(dto.getFolioSolicitud());
        entidad.setFechaFormalizacion(dto.getFechaFormalizacion());
        entidad.setFechaInicio(dto.getFechaInicio());
        entidad.setFechaFin(dto.getFechaFin());
        entidad.setTarifaAcordada(dto.getTarifaAcordada());
        entidad.setDepositoGarantia(dto.getDepositoGarantia());
        entidad.setEstado(dto.getEstado());
        entidad.setCondicionesAcordadas(dto.getCondicionesAcordadas());
        entidad.setCliente(ClienteMapper.aEntidad(dto.getCliente()));
        entidad.setUnidad(UnidadFisicaMapper.aEntidad(dto.getUnidad()));
        List<AccesorioEntidad> accesorios = new ArrayList<>();
        if (dto.getAccesorios() != null) {
            for (AccesorioDTO accesorio : dto.getAccesorios()) {
                accesorios.add(AccesorioMapper.aEntidad(accesorio));
            }
        }
        entidad.setAccesorios(accesorios);
        entidad.setOrdenEntrega(OrdenEntregaMapper.aEntidad(dto.getOrdenEntrega()));
        return entidad;
    }
}
