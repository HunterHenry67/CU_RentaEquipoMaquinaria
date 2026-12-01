/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.mappers;

import DTO_negocio.ContratacionRentaDTO;
import dominio.ContratacionRentaEntidad;

public class ContratacionRentaMapper {

    private ContratacionRentaMapper() {
    }

    public static ContratacionRentaEntidad aEntidad(String folio, ContratacionRentaDTO dto) {
        if (dto == null) {
            return null;
        }
        ContratacionRentaEntidad entidad = new ContratacionRentaEntidad();
        entidad.setIdContratacion(dto.getIdContratacion());
        entidad.setFolioSolicitud(folio);
        entidad.setFechaFormalizacion(dto.getFechaFormalizacion());
        entidad.setFechaInicio(dto.getFechaInicio());
        entidad.setFechaFin(dto.getFechaFin());
        entidad.setTarifaAcordada(dto.getTarifaAcordada());
        entidad.setDepositoGarantia(dto.getDepositoGarantia());
        entidad.setEstado(dto.getEstado());
        entidad.setCondicionesAcordadas(dto.getCondicionesAcordadas());
        entidad.setCliente(ClienteMapper.aEntidad(dto.getCliente()));
        entidad.setUnidad(UnidadFisicaMapper.aEntidad(dto.getUnidad()));
        entidad.setAccesorios(AccesorioMapper.aEntidadLista(dto.getAccesorios()));
        entidad.setOrdenEntrega(OrdenEntregaMapper.aEntidad(dto.getOrdenEntrega()));
        return entidad;
    }

    public static ContratacionRentaDTO aDTO(ContratacionRentaEntidad entidad) {
        if (entidad == null) {
            return null;
        }
        return new ContratacionRentaDTO(entidad.getIdContratacion(), entidad.getFechaFormalizacion(), entidad.getFechaInicio(),
                entidad.getFechaFin(), entidad.getTarifaAcordada(), entidad.getDepositoGarantia(), entidad.getEstado(),
                entidad.getCondicionesAcordadas(), ClienteMapper.aDTO(entidad.getCliente()),
                UnidadFisicaMapper.aDTO(entidad.getUnidad()), AccesorioMapper.aDTOLista(entidad.getAccesorios()),
                OrdenEntregaMapper.aDTO(entidad.getOrdenEntrega()));
    }
}
