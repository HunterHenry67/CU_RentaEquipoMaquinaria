/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO_negocio;

import java.time.LocalDate;

/**
 *
 * @author alexg
 */
public class MantenimientoPreventivoDTO implements java.io.Serializable {

    private Long idMantenimientoPreventivo;
    private Long idUnidad;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String motivo;
    private String estado;

    public MantenimientoPreventivoDTO() {
    }

    public MantenimientoPreventivoDTO(Long idMantenimientoPreventivo, Long idUnidad, LocalDate fechaInicio, LocalDate fechaFin, String motivo, String estado) {

        this.idMantenimientoPreventivo = idMantenimientoPreventivo;
        this.idUnidad = idUnidad;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.motivo = motivo;
        this.estado = estado;
    }

    public Long getIdMantenimientoPreventivo() {
        return idMantenimientoPreventivo;
    }

    public void setIdMantenimientoPreventivo(Long idMantenimientoPreventivo) {
        this.idMantenimientoPreventivo = idMantenimientoPreventivo;
    }

    public Long getIdUnidad() {
        return idUnidad;
    }

    public void setIdUnidad(Long idUnidad) {
        this.idUnidad = idUnidad;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
