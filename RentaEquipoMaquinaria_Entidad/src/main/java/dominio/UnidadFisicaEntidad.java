/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

import java.util.List;

/**
 *
 * @author BALAMRUSH
 */
public class UnidadFisicaEntidad {
    
    private Long idUnidad;
    private String numeroEconomico;
    private String estadoUnidad;
    private String ubicacion;
    private Integer horasUso;
    private List<OcupacionUnidadEntidad> ocupaciones;
    private String modelo;

    public UnidadFisicaEntidad() {
    }

    public Long getIdUnidad() {
        return idUnidad;
    }

    public void setIdUnidad(Long idUnidad) {
        this.idUnidad = idUnidad;
    }

    public String getNumeroEconomico() {
        return numeroEconomico;
    }

    public void setNumeroEconomico(String numeroEconomico) {
        this.numeroEconomico = numeroEconomico;
    }

    public String getEstadoUnidad() {
        return estadoUnidad;
    }

    public void setEstadoUnidad(String estadoUnidad) {
        this.estadoUnidad = estadoUnidad;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public Integer getHorasUso() {
        return horasUso;
    }

    public void setHorasUso(Integer horasUso) {
        this.horasUso = horasUso;
    }

    public List<OcupacionUnidadEntidad> getOcupaciones() {
        return ocupaciones;
    }

    public void setOcupaciones(List<OcupacionUnidadEntidad> ocupaciones) {
        this.ocupaciones = ocupaciones;
    }
    
    
}
