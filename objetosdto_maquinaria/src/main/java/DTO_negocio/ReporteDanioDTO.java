/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO_negocio;

import java.util.List;

/**
 *
 * @author BALAMRUSH
 */
public class ReporteDanioDTO {
    
    private String idReporte;
    private String idRegistroDanio;
    private UnidadFisicaDTO unidad;
    private String estado;
    private List<DetalleDanioDTO> detalles;

    
    public ReporteDanioDTO() {
    }
    
    public String getIdReporte(){
        return idReporte;
    }
    
    public void setIdRepote(String idReporte){
        this.idReporte = idReporte;
    }
    
    public String getIdRegistroDanio() {
        return idRegistroDanio;
    }

    public void setIdRegistroDanio(String idRegistroDanio) {
        this.idRegistroDanio = idRegistroDanio;
    }

    public UnidadFisicaDTO getUnidad() {
        return unidad;
    }

    public void setUnidad(UnidadFisicaDTO unidad) {
        this.unidad = unidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public List<DetalleDanioDTO> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleDanioDTO> detalles) {
        this.detalles = detalles;
    }
    
    
}
