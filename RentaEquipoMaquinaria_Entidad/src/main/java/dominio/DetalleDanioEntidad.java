/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

/**
 *
 * @author BALAMRUSH
 */
public class DetalleDanioEntidad {
    
    private Long idDetalleDanio;
    private String nombre;
    private String prioridad;
    private String gravedad;
    private String descripcion;

    public DetalleDanioEntidad() {
    }

    public Long getIdDetalleDanio() {
        return idDetalleDanio;
    }

    public void setIdDetalleDanio(Long idDetalleDanio) {
        this.idDetalleDanio = idDetalleDanio;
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
