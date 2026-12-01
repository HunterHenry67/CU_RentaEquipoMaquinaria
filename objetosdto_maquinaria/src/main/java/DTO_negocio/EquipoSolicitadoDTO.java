/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO_negocio;

public class EquipoSolicitadoDTO implements java.io.Serializable {

    private String descripcionEquipo;
    private Integer cantidad;

    public EquipoSolicitadoDTO() {
    }

    public EquipoSolicitadoDTO(String descripcionEquipo, Integer cantidad) {
        this.descripcionEquipo = descripcionEquipo;
        this.cantidad = cantidad;
    }

    public String getDescripcionEquipo() {
        return descripcionEquipo;
    }

    public void setDescripcionEquipo(String descripcionEquipo) {
        this.descripcionEquipo = descripcionEquipo;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }
}
