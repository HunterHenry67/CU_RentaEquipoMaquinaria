package DTO_negocio;

import java.io.Serializable;

/**
 * Trabajo hecho para atender un daño.
 */
public class TrabajoMantenimientoDTO implements Serializable {

    private Long idTrabajo;
    private Long idMantenimiento;
    private Long idDano;
    private String trabajoRealizado;
    private String resultado;

    public TrabajoMantenimientoDTO() {
    }

    public TrabajoMantenimientoDTO(Long idTrabajo, Long idMantenimiento, Long idDano, String trabajoRealizado, String resultado) {
        this.idTrabajo = idTrabajo;
        this.idMantenimiento = idMantenimiento;
        this.idDano = idDano;
        this.trabajoRealizado = trabajoRealizado;
        this.resultado = resultado;
    }

    public Long getIdTrabajo() {
        return idTrabajo;
    }

    public void setIdTrabajo(Long idTrabajo) {
        this.idTrabajo = idTrabajo;
    }

    public Long getIdMantenimiento() {
        return idMantenimiento;
    }

    public void setIdMantenimiento(Long idMantenimiento) {
        this.idMantenimiento = idMantenimiento;
    }

    public Long getIdDano() {
        return idDano;
    }

    public void setIdDano(Long idDano) {
        this.idDano = idDano;
    }

    public String getTrabajoRealizado() {
        return trabajoRealizado;
    }

    public void setTrabajoRealizado(String trabajoRealizado) {
        this.trabajoRealizado = trabajoRealizado;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }
}
