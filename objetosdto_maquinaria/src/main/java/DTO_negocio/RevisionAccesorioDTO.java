package DTO_negocio;

import java.time.LocalDate;

public class RevisionAccesorioDTO implements java.io.Serializable {

    private Long idRevisionAccesorio;
    private AccesorioDTO accesorio;
    private String estadoAccesorio;
    private LocalDate fechaCompromiso;
    private Double costoReposicion;

    public RevisionAccesorioDTO() {
    }

    public RevisionAccesorioDTO(Long idRevisionAccesorio, AccesorioDTO accesorio, String estadoAccesorio, LocalDate fechaCompromiso, Double costoReposicion) {
        this.idRevisionAccesorio = idRevisionAccesorio;
        this.accesorio = accesorio;
        this.estadoAccesorio = estadoAccesorio;
        this.fechaCompromiso = fechaCompromiso;
        this.costoReposicion = costoReposicion;
    }

    public Long getIdRevisionAccesorio() {
        return idRevisionAccesorio;
    }

    public void setIdRevisionAccesorio(Long idRevisionAccesorio) {
        this.idRevisionAccesorio = idRevisionAccesorio;
    }

    public AccesorioDTO getAccesorio() {
        return accesorio;
    }

    public void setAccesorio(AccesorioDTO accesorio) {
        this.accesorio = accesorio;
    }

    public String getEstadoAccesorio() {
        return estadoAccesorio;
    }

    public void setEstadoAccesorio(String estadoAccesorio) {
        this.estadoAccesorio = estadoAccesorio;
    }

    public LocalDate getFechaCompromiso() {
        return fechaCompromiso;
    }

    public void setFechaCompromiso(LocalDate fechaCompromiso) {
        this.fechaCompromiso = fechaCompromiso;
    }

    public Double getCostoReposicion() {
        return costoReposicion;
    }

    public void setCostoReposicion(Double costoReposicion) {
        this.costoReposicion = costoReposicion;
    }
}
