/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.mappers;

import DTO_negocio.ContratacionRentaDTO;
import DTO_negocio.UnidadRentadaDTO;
import dominio.ContratacionRentaEntidad;
import dominio.UnidadRentadaEntidad;
import java.util.ArrayList;
import java.util.List;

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
        List<UnidadRentadaEntidad> unidadesRentadas = new ArrayList<>();
        if (dto.getUnidadesRentadas() != null) {
            for (UnidadRentadaDTO rentada : dto.getUnidadesRentadas()) {
                unidadesRentadas.add(new UnidadRentadaEntidad(UnidadFisicaMapper.aEntidad(rentada.getUnidad()),
                        rentada.getNombreEquipo(), AccesorioMapper.aEntidadLista(rentada.getAccesorios())));
            }
        }
        entidad.setUnidadesRentadas(unidadesRentadas);
        return entidad;
    }

    public static ContratacionRentaDTO aDTO(ContratacionRentaEntidad entidad) {
        if (entidad == null) {
            return null;
        }
        ContratacionRentaDTO dto = new ContratacionRentaDTO(entidad.getIdContratacion(), entidad.getFechaFormalizacion(), entidad.getFechaInicio(),
                entidad.getFechaFin(), entidad.getTarifaAcordada(), entidad.getDepositoGarantia(), entidad.getEstado(),
                entidad.getCondicionesAcordadas(), ClienteMapper.aDTO(entidad.getCliente()),
                UnidadFisicaMapper.aDTO(entidad.getUnidad()), AccesorioMapper.aDTOLista(entidad.getAccesorios()),
                OrdenEntregaMapper.aDTO(entidad.getOrdenEntrega()));
        dto.setFolio(entidad.getFolioSolicitud());
        List<UnidadRentadaDTO> unidadesRentadas = new ArrayList<>();
        if (entidad.getUnidadesRentadas() != null) {
            for (UnidadRentadaEntidad rentada : entidad.getUnidadesRentadas()) {
                unidadesRentadas.add(new UnidadRentadaDTO(UnidadFisicaMapper.aDTO(rentada.getUnidad()),
                        rentada.getNombreEquipo(), AccesorioMapper.aDTOLista(rentada.getAccesorios())));
            }
        }
        dto.setUnidadesRentadas(unidadesRentadas);
        return dto;
    }
}
