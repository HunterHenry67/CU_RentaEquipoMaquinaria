package dominio;

import java.time.LocalDate;

/**
 * MantenimientoEntidad de una unidad.
 */
public class MantenimientoEntidad {

    private Long idMantenimiento;
    private Long idUnidad;
    private String tipoMantenimiento;
    private LocalDate fechaRealizacion;
    private String observaciones;

    public MantenimientoEntidad() {
    }

    public MantenimientoEntidad(Long idMantenimiento, Long idUnidad, String tipoMantenimiento, LocalDate fechaRealizacion, String observaciones) {
        this.idMantenimiento = idMantenimiento;
        this.idUnidad = idUnidad;
        this.tipoMantenimiento = tipoMantenimiento;
        this.fechaRealizacion = fechaRealizacion;
        this.observaciones = observaciones;
    }

    public Long getIdMantenimiento() {
        return idMantenimiento;
    }

    public void setIdMantenimiento(Long idMantenimiento) {
        this.idMantenimiento = idMantenimiento;
    }

    public Long getIdUnidad() {
        return idUnidad;
    }

    public void setIdUnidad(Long idUnidad) {
        this.idUnidad = idUnidad;
    }

    public String getTipoMantenimiento() {
        return tipoMantenimiento;
    }

    public void setTipoMantenimiento(String tipoMantenimiento) {
        this.tipoMantenimiento = tipoMantenimiento;
    }

    public LocalDate getFechaRealizacion() {
        return fechaRealizacion;
    }

    public void setFechaRealizacion(LocalDate fechaRealizacion) {
        this.fechaRealizacion = fechaRealizacion;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}
