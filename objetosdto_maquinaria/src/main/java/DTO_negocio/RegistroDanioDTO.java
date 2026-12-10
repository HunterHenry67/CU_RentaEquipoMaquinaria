package DTO_negocio;

import java.io.Serializable;

/**
 * Reporte de daños de la unidad con su estado.
 */
public class RegistroDanioDTO implements Serializable {

    private Long idRegistroDanio;
    private Long idUnidad;
    private String estado;

    public RegistroDanioDTO() {
    }

    public RegistroDanioDTO(Long idRegistroDanio, Long idUnidad, String estado) {
        this.idRegistroDanio = idRegistroDanio;
        this.idUnidad = idUnidad;
        this.estado = estado;
    }

    public Long getIdRegistroDanio() {
        return idRegistroDanio;
    }

    public void setIdRegistroDanio(Long idRegistroDanio) {
        this.idRegistroDanio = idRegistroDanio;
    }

    public Long getIdUnidad() {
        return idUnidad;
    }

    public void setIdUnidad(Long idUnidad) {
        this.idUnidad = idUnidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
