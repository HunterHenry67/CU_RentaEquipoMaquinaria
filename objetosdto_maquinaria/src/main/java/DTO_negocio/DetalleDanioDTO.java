package DTO_negocio;

import java.io.Serializable;

/**
 * Daño del reporte de la unidad.
 */
public class DetalleDanioDTO implements Serializable {

    private Long idDano;
    private String descripcion;
    private String gravedad;
    private Boolean atendido;

    public DetalleDanioDTO() {
    }

    public DetalleDanioDTO(Long idDano, String descripcion, String gravedad, Boolean atendido) {
        this.idDano = idDano;
        this.descripcion = descripcion;
        this.gravedad = gravedad;
        this.atendido = atendido;
    }

    public Long getIdDano() {
        return idDano;
    }

    public void setIdDano(Long idDano) {
        this.idDano = idDano;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getGravedad() {
        return gravedad;
    }

    public void setGravedad(String gravedad) {
        this.gravedad = gravedad;
    }

    public Boolean getAtendido() {
        return atendido;
    }

    public void setAtendido(Boolean atendido) {
        this.atendido = atendido;
    }
}
