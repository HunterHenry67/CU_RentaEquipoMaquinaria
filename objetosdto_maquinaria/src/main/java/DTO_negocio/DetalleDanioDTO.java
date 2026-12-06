/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO_negocio;

/**
 *
 * @author BALAMRUSH
 */
public class DetalleDanioDTO {
    
    private Long idDetalleDannio;
    private String nombre;
    private String prioridad;
    private String gravedad;
    private String descripcion;

    public DetalleDanioDTO() {
    }

    public Long getIdDetalleDannio() {
        return idDetalleDannio;
    }

    public void setIdDetalleDannio(Long idDetalleDannio) {
        this.idDetalleDannio = idDetalleDannio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public String getGravedad() {
        return gravedad;
    }

    public void setGravedad(String gravedad) {
        this.gravedad = gravedad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    
}
