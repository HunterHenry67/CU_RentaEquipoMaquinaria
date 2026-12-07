/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author BALAMRUSH
 */
public class ReporteDanioEntidad {
    
    private Long idRegistroDanio;
    private Long idUnidad;
    private String estado;
    private LocalDate fechaRegistro;
    private List<DetalleDanioEntidad> detalles = new ArrayList<>();

    public ReporteDanioEntidad() {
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

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public List<DetalleDanioEntidad> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleDanioEntidad> detalles) {
        this.detalles = detalles;
    }
    
    public void agregarDetalle(DetalleDanioEntidad detalle) {
        detalles.add(detalle);
    } 
}
