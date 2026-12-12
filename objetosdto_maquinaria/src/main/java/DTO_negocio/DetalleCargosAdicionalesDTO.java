package DTO_negocio;

public class DetalleCargosAdicionalesDTO implements java.io.Serializable {

    private Long idDetalleCargosAdicionales;
    private String concepto;
    private String detalleConcepto;
    private Double importe;

    public DetalleCargosAdicionalesDTO() {
    }

    public DetalleCargosAdicionalesDTO(Long idDetalleCargosAdicionales, String concepto, String detalleConcepto, Double importe) {
        this.idDetalleCargosAdicionales = idDetalleCargosAdicionales;
        this.concepto = concepto;
        this.detalleConcepto = detalleConcepto;
        this.importe = importe;
    }

    public Long getIdDetalleCargosAdicionales() {
        return idDetalleCargosAdicionales;
    }

    public void setIdDetalleCargosAdicionales(Long idDetalleCargosAdicionales) {
        this.idDetalleCargosAdicionales = idDetalleCargosAdicionales;
    }

    public String getConcepto() {
        return concepto;
    }

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }

    public String getDetalleConcepto() {
        return detalleConcepto;
    }

    public void setDetalleConcepto(String detalleConcepto) {
        this.detalleConcepto = detalleConcepto;
    }

    public Double getImporte() {
        return importe;
    }

    public void setImporte(Double importe) {
        this.importe = importe;
    }
}
