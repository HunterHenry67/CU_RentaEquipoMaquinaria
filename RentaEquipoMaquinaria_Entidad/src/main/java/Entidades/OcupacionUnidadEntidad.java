/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import java.time.LocalDate;

/**
 *
 * @author BALAMRUSH
 */
public class OcupacionUnidadEntidad {
    
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String motivoOcupacion;
    private String estadoOcupacion;

    public OcupacionUnidadEntidad() {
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

    public String getMotivoOcupacion() {
        return motivoOcupacion;
    }

    public void setMotivoOcupacion(String motivoOcupacion) {
        this.motivoOcupacion = motivoOcupacion;
    }

    public String getEstadoOcupacion() {
        return estadoOcupacion;
    }

    public void setEstadoOcupacion(String estadoOcupacion) {
        this.estadoOcupacion = estadoOcupacion;
    }
    
    
}
