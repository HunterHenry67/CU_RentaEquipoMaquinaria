/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.mappers;

import DTO_negocio.CotizacionDTO;
import DTO_negocio.DetalleCotizacionDTO;
import dominio.CotizacionEntidad;
import dominio.DetalleCotizacionEntidad;
import java.util.ArrayList;
import java.util.List;

public class CotizacionMapper {

    private CotizacionMapper() {
    }

    public static CotizacionEntidad aEntidad(String folio, CotizacionDTO dto) {
        if (dto == null) {
            return null;
        }
        CotizacionEntidad entidad = new CotizacionEntidad();
        entidad.setIdCotizacion(dto.getIdCotizacion());
        entidad.setFolioSolicitud(folio);
        entidad.setFechaEmision(dto.getFechaEmision());
        entidad.setVigencia(dto.getVigencia());
        entidad.setSubtotal(dto.getSubtotal());
        entidad.setIva(dto.getIva());
        entidad.setTotal(dto.getTotal());
        entidad.setDepositoGarantia(dto.getDepositoGarantia());
        List<DetalleCotizacionEntidad> detalles = new ArrayList<>();
        if (dto.getDetalles() != null) {
            for (DetalleCotizacionDTO detalle : dto.getDetalles()) {
                detalles.add(detalleAEntidad(detalle));
            }
        }
        entidad.setDetalles(detalles);
        return entidad;
    }

    public static CotizacionDTO aDTO(CotizacionEntidad entidad) {
        if (entidad == null) {
            return null;
        }
        CotizacionDTO dto = new CotizacionDTO();
        dto.setIdCotizacion(entidad.getIdCotizacion());
        dto.setFechaEmision(entidad.getFechaEmision());
        dto.setVigencia(entidad.getVigencia());
        dto.setSubtotal(entidad.getSubtotal());
        dto.setIva(entidad.getIva());
        dto.setTotal(entidad.getTotal());
        dto.setDepositoGarantia(entidad.getDepositoGarantia());
        List<DetalleCotizacionDTO> detalles = new ArrayList<>();
        if (entidad.getDetalles() != null) {
            for (DetalleCotizacionEntidad detalle : entidad.getDetalles()) {
                detalles.add(detalleADTO(detalle));
            }
        }
        dto.setDetalles(detalles);
        return dto;
    }

    private static DetalleCotizacionEntidad detalleAEntidad(DetalleCotizacionDTO dto) {
        DetalleCotizacionEntidad entidad = new DetalleCotizacionEntidad();
        entidad.setTipoConcepto(dto.getTipoConcepto());
        entidad.setDescripcion(dto.getDescripcion());
        entidad.setCantidad(dto.getCantidad());
        entidad.setPrecioUnitario(dto.getPrecioUnitario());
        entidad.setImporte(dto.getImporte());
        entidad.setEquipo(EquipoMapper.aEntidad(dto.getEquipo()));
        entidad.setAccesorio(AccesorioMapper.aEntidad(dto.getAccesorio()));
        return entidad;
    }

    private static DetalleCotizacionDTO detalleADTO(DetalleCotizacionEntidad entidad) {
        return new DetalleCotizacionDTO(entidad.getTipoConcepto(), entidad.getDescripcion(), entidad.getCantidad(),
                entidad.getPrecioUnitario(), entidad.getImporte(), EquipoMapper.aDTO(entidad.getEquipo()),
                AccesorioMapper.aDTO(entidad.getAccesorio()));
    }
}
