package DTO_negocio;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Mantenimiento de una unidad con sus trabajos.
 */
public class MantenimientoDTO implements Serializable {

    private Long idMantenimiento;
    private Long idUnidad;
    private String tipoMantenimiento;
    private LocalDate fechaRealizacion;
    private String observaciones;
    private List<TrabajoMantenimientoDTO> trabajos;
    private UnidadFisicaDTO unidad;
    private Integer danosAtendidos;
    private Integer totalDanos;

    public MantenimientoDTO() {
        this.trabajos = new ArrayList<>();
    }

    public MantenimientoDTO(Long idMantenimiento, Long idUnidad, String tipoMantenimiento, LocalDate fechaRealizacion, String observaciones, List<TrabajoMantenimientoDTO> trabajos, UnidadFisicaDTO unidad, Integer danosAtendidos, Integer totalDanos) {
        this.idMantenimiento = idMantenimiento;
        this.idUnidad = idUnidad;
        this.tipoMantenimiento = tipoMantenimiento;
        this.fechaRealizacion = fechaRealizacion;
        this.observaciones = observaciones;
        this.trabajos = trabajos == null ? new ArrayList<>() : new ArrayList<>(trabajos);
        this.unidad = unidad;
        this.danosAtendidos = danosAtendidos;
        this.totalDanos = totalDanos;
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

    public List<TrabajoMantenimientoDTO> getTrabajos() {
        return trabajos;
    }

    public void setTrabajos(List<TrabajoMantenimientoDTO> trabajos) {
        this.trabajos = trabajos == null ? new ArrayList<>() : new ArrayList<>(trabajos);
    }

    public UnidadFisicaDTO getUnidad() {
        return unidad;
    }

    public void setUnidad(UnidadFisicaDTO unidad) {
        this.unidad = unidad;
    }

    public Integer getDanosAtendidos() {
        return danosAtendidos;
    }

    public void setDanosAtendidos(Integer danosAtendidos) {
        this.danosAtendidos = danosAtendidos;
    }

    public Integer getTotalDanos() {
        return totalDanos;
    }

    public void setTotalDanos(Integer totalDanos) {
        this.totalDanos = totalDanos;
    }
}
