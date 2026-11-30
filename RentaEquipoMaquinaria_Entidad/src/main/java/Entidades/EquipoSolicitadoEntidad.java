/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

/**
 *
 * @author BALAMRUSH
 */
public class EquipoSolicitadoEntidad {
    private String descripcionEquipo;
    private Integer cantidad;
    private EvaluacionTecnicaEntidad evaluacion;

    public EquipoSolicitadoEntidad() {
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

    public EvaluacionTecnicaEntidad getEvaluacion() {
        return evaluacion;
    }

    public void setEvaluacion(EvaluacionTecnicaEntidad evaluacion) {
        this.evaluacion = evaluacion;
    }
    
    
}
