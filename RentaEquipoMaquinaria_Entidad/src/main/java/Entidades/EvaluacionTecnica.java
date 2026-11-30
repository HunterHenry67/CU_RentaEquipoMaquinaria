/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import java.time.LocalDate;

/**
 *
 * @author alejandromontijo
 */
public class EvaluacionTecnica {

    private String resultado;
    private String motivoIncumplimiento;
    private LocalDate fechaEvaluacion;
    private EquipoEntidad recomendado;
    private EquipoEntidad alternativo;

    public EvaluacionTecnica() {
    }

    public EvaluacionTecnica(String resultado, String motivoIncumplimiento, LocalDate fechaEvaluacion, EquipoEntidad recomendado, EquipoEntidad alternativo) {
        this.resultado = resultado;
        this.motivoIncumplimiento = motivoIncumplimiento;
        this.fechaEvaluacion = fechaEvaluacion;
        this.recomendado = recomendado;
        this.alternativo = alternativo;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public String getMotivoIncumplimiento() {
        return motivoIncumplimiento;
    }

    public void setMotivoIncumplimiento(String motivoIncumplimiento) {
        this.motivoIncumplimiento = motivoIncumplimiento;
    }

    public LocalDate getFechaEvaluacion() {
        return fechaEvaluacion;
    }

    public void setFechaEvaluacion(LocalDate fechaEvaluacion) {
        this.fechaEvaluacion = fechaEvaluacion;
    }

    public EquipoEntidad getRecomendado() {
        return recomendado;
    }

    public void setRecomendado(EquipoEntidad recomendado) {
        this.recomendado = recomendado;
    }

    public EquipoEntidad getAlternativo() {
        return alternativo;
    }

    public void setAlternativo(EquipoEntidad alternativo) {
        this.alternativo = alternativo;
    }
}
