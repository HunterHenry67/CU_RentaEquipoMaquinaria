/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

/**
 *
 * @author alejandromontijo
 */
public class EquipoSolicitadoEntidad {

    private String descripcionEquipo;
    private Integer cantidad;
    private EvaluacionTecnica evaluacion;

    public EquipoSolicitadoEntidad() {
    }

    public EquipoSolicitadoEntidad(String descripcionEquipo, Integer cantidad, EvaluacionTecnica evaluacion) {
        this.descripcionEquipo = descripcionEquipo;
        this.cantidad = cantidad;
        this.evaluacion = evaluacion;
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

    public EvaluacionTecnica getEvaluacion() {
        return evaluacion;
    }

    public void setEvaluacion(EvaluacionTecnica evaluacion) {
        this.evaluacion = evaluacion;
    }
}
