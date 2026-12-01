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
public class CancelacionEntidad {
    
    private String folio;
    private String motivo;
    private LocalDate fechaCancelacion;
    private SolicitudRentaEntidad solicitud;

    public CancelacionEntidad() {
    }

    public String getFolio() {
        return folio;
    }

    public void setFolio(String folio) {
        this.folio = folio;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public LocalDate getFechaCancelacion() {
        return fechaCancelacion;
    }

    public void setFechaCancelacion(LocalDate fechaCancelacion) {
        this.fechaCancelacion = fechaCancelacion;
    }

    public SolicitudRentaEntidad getSolicitud() {
        return solicitud;
    }

    public void setSolicitud(SolicitudRentaEntidad solicitud) {
        this.solicitud = solicitud;
    }
    
    
}
