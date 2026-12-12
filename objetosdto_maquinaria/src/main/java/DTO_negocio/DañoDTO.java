package DTO_negocio;

public class DañoDTO implements java.io.Serializable {

    private Long idDaño;
    private String puntoRevision;
    private String descripcion;
    private Double costoEstimado;
    private String responsable;

    public DañoDTO() {
    }

    public DañoDTO(Long idDaño, String puntoRevision, String descripcion, Double costoEstimado, String responsable) {
        this.idDaño = idDaño;
        this.puntoRevision = puntoRevision;
        this.descripcion = descripcion;
        this.costoEstimado = costoEstimado;
        this.responsable = responsable;
    }

    public Long getIdDaño() {
        return idDaño;
    }

    public void setIdDaño(Long idDaño) {
        this.idDaño = idDaño;
    }

    public String getPuntoRevision() {
        return puntoRevision;
    }

    public void setPuntoRevision(String puntoRevision) {
        this.puntoRevision = puntoRevision;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getCostoEstimado() {
        return costoEstimado;
    }

    public void setCostoEstimado(Double costoEstimado) {
        this.costoEstimado = costoEstimado;
    }

    public String getResponsable() {
        return responsable;
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }
}
