package dominio;

import java.util.ArrayList;
import java.util.List;

public class CargosAdicionalesEntidad {

    private Long idCargosAdicionales;
    private Double subtotal;
    private Double iva;
    private Double total;
    private List<DetalleCargosAdicionalesEntidad> detalles = new ArrayList<>();

    public CargosAdicionalesEntidad() {
    }

    public CargosAdicionalesEntidad(Long idCargosAdicionales, Double subtotal, Double iva, Double total, List<DetalleCargosAdicionalesEntidad> detalles) {
        this.idCargosAdicionales = idCargosAdicionales;
        this.subtotal = subtotal;
        this.iva = iva;
        this.total = total;
        this.detalles = detalles;
    }

    public Long getIdCargosAdicionales() {
        return idCargosAdicionales;
    }

    public void setIdCargosAdicionales(Long idCargosAdicionales) {
        this.idCargosAdicionales = idCargosAdicionales;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }

    public Double getIva() {
        return iva;
    }

    public void setIva(Double iva) {
        this.iva = iva;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public List<DetalleCargosAdicionalesEntidad> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleCargosAdicionalesEntidad> detalles) {
        this.detalles = detalles;
    }
}
