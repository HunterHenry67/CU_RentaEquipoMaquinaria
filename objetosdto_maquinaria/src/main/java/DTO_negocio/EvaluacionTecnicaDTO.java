/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO_negocio;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EvaluacionTecnicaDTO implements java.io.Serializable {

    private String folioSolicitud;
    private String resultado;
    private String motivoIncumplimiento;
    private LocalDate fechaEvaluacion;
    private EquipoDTO recomendado;
    private EquipoDTO alternativo;
    private List<AccesorioDTO> accesorios = new ArrayList<>();

    public EvaluacionTecnicaDTO() {
    }

    public EvaluacionTecnicaDTO(String folioSolicitud, String resultado, String motivoIncumplimiento, LocalDate fechaEvaluacion, EquipoDTO recomendado, EquipoDTO alternativo, List<AccesorioDTO> accesorios) {
        this.folioSolicitud = folioSolicitud;
        this.resultado = resultado;
        this.motivoIncumplimiento = motivoIncumplimiento;
        this.fechaEvaluacion = fechaEvaluacion;
        this.recomendado = recomendado;
        this.alternativo = alternativo;
        this.accesorios = accesorios;
    }

    public String getFolioSolicitud() {
        return folioSolicitud;
    }

    public void setFolioSolicitud(String folioSolicitud) {
        this.folioSolicitud = folioSolicitud;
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

    public EquipoDTO getRecomendado() {
        return recomendado;
    }

    public void setRecomendado(EquipoDTO recomendado) {
        this.recomendado = recomendado;
    }

    public EquipoDTO getAlternativo() {
        return alternativo;
    }

    public void setAlternativo(EquipoDTO alternativo) {
        this.alternativo = alternativo;
    }

    public List<AccesorioDTO> getAccesorios() {
        return accesorios;
    }

    public void setAccesorios(List<AccesorioDTO> accesorios) {
        this.accesorios = accesorios;
    }
}
