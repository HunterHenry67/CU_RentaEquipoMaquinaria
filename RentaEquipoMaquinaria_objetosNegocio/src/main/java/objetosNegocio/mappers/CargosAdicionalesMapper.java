package objetosNegocio.mappers;

import DTO_negocio.CargosAdicionalesDTO;
import DTO_negocio.DetalleCargosAdicionalesDTO;
import dominio.CargosAdicionalesEntidad;
import dominio.DetalleCargosAdicionalesEntidad;
import java.util.ArrayList;
import java.util.List;

public class CargosAdicionalesMapper {

    private CargosAdicionalesMapper() {
    }

    public static CargosAdicionalesEntidad aEntidad(CargosAdicionalesDTO dto) {
        if (dto == null) {
            return null;
        }
        CargosAdicionalesEntidad entidad = new CargosAdicionalesEntidad();
        entidad.setIdCargosAdicionales(dto.getIdCargosAdicionales());
        entidad.setSubtotal(dto.getSubtotal());
        entidad.setIva(dto.getIva());
        entidad.setTotal(dto.getTotal());
        List<DetalleCargosAdicionalesEntidad> detalles = new ArrayList<>();
        if (dto.getDetalles() != null) {
            for (DetalleCargosAdicionalesDTO detalle : dto.getDetalles()) {
                detalles.add(new DetalleCargosAdicionalesEntidad(detalle.getIdDetalleCargosAdicionales(),
                        detalle.getConcepto(), detalle.getDetalleConcepto(), detalle.getImporte()));
            }
        }
        entidad.setDetalles(detalles);
        return entidad;
    }

    public static CargosAdicionalesDTO aDTO(CargosAdicionalesEntidad entidad) {
        if (entidad == null) {
            return null;
        }
        CargosAdicionalesDTO dto = new CargosAdicionalesDTO();
        dto.setIdCargosAdicionales(entidad.getIdCargosAdicionales());
        dto.setSubtotal(entidad.getSubtotal());
        dto.setIva(entidad.getIva());
        dto.setTotal(entidad.getTotal());
        List<DetalleCargosAdicionalesDTO> detalles = new ArrayList<>();
        if (entidad.getDetalles() != null) {
            for (DetalleCargosAdicionalesEntidad detalle : entidad.getDetalles()) {
                detalles.add(new DetalleCargosAdicionalesDTO(detalle.getIdDetalleCargosAdicionales(),
                        detalle.getConcepto(), detalle.getDetalleConcepto(), detalle.getImporte()));
            }
        }
        dto.setDetalles(detalles);
        return dto;
    }
}
