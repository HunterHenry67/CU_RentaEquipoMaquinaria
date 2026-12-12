package DTO_negocio;

import java.util.ArrayList;
import java.util.List;

public class CargosAdicionalesDTO implements java.io.Serializable {

    private Long idCargosAdicionales;
    private String folio;
    private Double subtotal;
    private Double iva;
    private Double total;
    private Boolean confirmados;
    private List<DetalleCargosAdicionalesDTO> detalles = new ArrayList<>();

    public CargosAdicionalesDTO() {
    }

    public CargosAdicionalesDTO(Long idCargosAdicionales, String folio, Double subtotal, Double iva, Double total, Boolean confirmados, List<DetalleCargosAdicionalesDTO> detalles) {
        this.idCargosAdicionales = idCargosAdicionales;
        this.folio = folio;
        this.subtotal = subtotal;
        this.iva = iva;
        this.total = total;
        this.confirmados = confirmados;
        this.detalles = detalles;
    }

    public Long getIdCargosAdicionales() {
        return idCargosAdicionales;
    }

    public void setIdCargosAdicionales(Long idCargosAdicionales) {
        this.idCargosAdicionales = idCargosAdicionales;
    }

    public String getFolio() {
        return folio;
    }

    public void setFolio(String folio) {
        this.folio = folio;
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

    public Boolean getConfirmados() {
        return confirmados;
    }

    public void setConfirmados(Boolean confirmados) {
        this.confirmados = confirmados;
    }

    public List<DetalleCargosAdicionalesDTO> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleCargosAdicionalesDTO> detalles) {
        this.detalles = detalles;
    }
}
