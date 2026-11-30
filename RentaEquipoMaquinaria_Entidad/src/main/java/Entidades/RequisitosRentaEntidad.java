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
public class RequisitosRentaEntidad {

    private Long idRequisito;
    private String descripcion;
    private Boolean esObligatorio;
    private String estadoRequisito;
    private Double monto;

    public RequisitosRentaEntidad() {
    }

    public RequisitosRentaEntidad(Long idRequisito, String descripcion, Boolean esObligatorio, String estadoRequisito, Double monto) {
        this.idRequisito = idRequisito;
        this.descripcion = descripcion;
        this.esObligatorio = esObligatorio;
        this.estadoRequisito = estadoRequisito;
        this.monto = monto;
    }

    public Long getIdRequisito() {
        return idRequisito;
    }

    public void setIdRequisito(Long idRequisito) {
        this.idRequisito = idRequisito;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Boolean getEsObligatorio() {
        return esObligatorio;
    }

    public void setEsObligatorio(Boolean esObligatorio) {
        this.esObligatorio = esObligatorio;
    }

    public String getEstadoRequisito() {
        return estadoRequisito;
    }

    public void setEstadoRequisito(String estadoRequisito) {
        this.estadoRequisito = estadoRequisito;
    }

    public Double getMonto() {
        return monto;
    }

    public void setMonto(Double monto) {
        this.monto = monto;
    }

}
