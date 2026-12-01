/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO_negocio;

import java.time.LocalDate;

/**
 *
 * @author BALAMRUSH
 */
public class CancelacionSolicitudDTO {
    private String folio;
    private String motivo;
    private LocalDate fechaCancelacion;
    private SolicitudRentaDTO solicitud;

    public CancelacionSolicitudDTO() {
    }
    
    public String getFolio(){
        return folio;
    }
    
    public String getMotivo(){
        return motivo;
    }
    
    public LocalDate getFechaCancelacion(){
        return fechaCancelacion;
    }
    
    public void setFolio(String folio){
        this.folio = folio;
    }
    
    public void setMotivo(String motivo){
        this.motivo = motivo;
    }
    
    public void setFechaCancelacion(LocalDate fechaCancelacion){
        this.fechaCancelacion = fechaCancelacion;
    }

    public SolicitudRentaDTO getSolicitud() {
        return solicitud;
    }

    public void setSolicitud(SolicitudRentaDTO solicitud) {
        this.solicitud = solicitud;
    }
    
    
          
}
