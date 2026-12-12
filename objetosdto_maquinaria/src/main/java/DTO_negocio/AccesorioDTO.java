/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO_negocio;

/**
 *
 * @author alejandromontijo
 */
public class AccesorioDTO implements java.io.Serializable {

    private Long idAccesorio;
    private String nombre;
    private String tipo;
    private Double costoRenta;
    private Boolean esObligatorio;
    private Integer cantidadDisponible;
    private Double costoReposicion;

    public AccesorioDTO() {
    }

    public AccesorioDTO(Long idAccesorio, String nombre, String tipo, Double costoRenta, Boolean esObligatorio) {
        this.idAccesorio = idAccesorio;
        this.nombre = nombre;
        this.tipo = tipo;
        this.costoRenta = costoRenta;
        this.esObligatorio = esObligatorio;
    }

    public Long getIdAccesorio() {
        return idAccesorio;
    }

    public void setIdAccesorio(Long idAccesorio) {
        this.idAccesorio = idAccesorio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Double getCostoRenta() {
        return costoRenta;
    }

    public void setCostoRenta(Double costoRenta) {
        this.costoRenta = costoRenta;
    }

    public Boolean getEsObligatorio() {
        return esObligatorio;
    }

    public void setEsObligatorio(Boolean esObligatorio) {
        this.esObligatorio = esObligatorio;
    }

    public Integer getCantidadDisponible() {
        return cantidadDisponible;
    }

    public void setCantidadDisponible(Integer cantidadDisponible) {
        this.cantidadDisponible = cantidadDisponible;
    }

    public Double getCostoReposicion() {
        return costoReposicion;
    }

    public void setCostoReposicion(Double costoReposicion) {
        this.costoReposicion = costoReposicion;
    }
}
