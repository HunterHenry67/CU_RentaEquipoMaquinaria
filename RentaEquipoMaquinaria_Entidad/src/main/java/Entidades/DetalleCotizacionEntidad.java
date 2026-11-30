/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

/**
 *  
 *
 * @author rafaelgb
 */
public class DetalleCotizacionEntidad {

    private Long idDetalle;
    private String tipoConcepto;
    private String descripcion;
    private Integer cantidad;
    private Double precioUnitario;
    private Double importe;
    private EquipoEntidad equipo;
    private AccesorioEntidad accesorio;

    public DetalleCotizacionEntidad() {
    }

    public DetalleCotizacionEntidad(Long idDetalle, String tipoConcepto, String descripcion, Integer cantidad, Double precioUnitario,
            Double importe, EquipoEntidad equipo, AccesorioEntidad accesorio) {
        this.idDetalle = idDetalle;
        this.tipoConcepto = tipoConcepto;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.importe = importe;
        this.equipo = equipo;
        this.accesorio = accesorio;
    }

    public Long getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(Long idDetalle) {
        this.idDetalle = idDetalle;
    }

    public String getTipoConcepto() {
        return tipoConcepto;
    }

    public void setTipoConcepto(String tipoConcepto) {
        this.tipoConcepto = tipoConcepto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(Double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public Double getImporte() {
        return importe;
    }

    public void setImporte(Double importe) {
        this.importe = importe;
    }

    public EquipoEntidad getEquipo() {
        return equipo;
    }

    public void setEquipo(EquipoEntidad equipo) {
        this.equipo = equipo;
    }

    public AccesorioEntidad getAccesorio() {
        return accesorio;
    }

    public void setAccesorio(AccesorioEntidad accesorio) {
        this.accesorio = accesorio;
    }

}
