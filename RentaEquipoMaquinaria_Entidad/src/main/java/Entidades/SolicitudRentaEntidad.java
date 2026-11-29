/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author alejandromontijo
 */
public class SolicitudRentaEntidad {

    private Long idSolicitud;
    private String folio;
    private LocalDate fechaSolicitud;
    private String nombreObra;
    private String direccionObra;
    private String descripcionActividad;
    private String condicionesEspeciales;
    private String estadoSolicitud;
    private String motivoCancelacion;
    private ClienteEntidad cliente;
    private PeriodoSolicitado periodo;
    private List<EquipoSolicitadoEntidad> equiposSolicitados;
    private List<RequerimientoTecnico> requerimientos;
    private List<RequisitoRenta> requisitos;
    private UnidadFisica unidadSeleccionada;

    public SolicitudRentaEntidad() {
    }

    public Long getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(Long idSolicitud) {
        this.idSolicitud = idSolicitud;
    }

    public String getFolio() {
        return folio;
    }

    public void setFolio(String folio) {
        this.folio = folio;
    }

    public LocalDate getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(LocalDate fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public String getNombreObra() {
        return nombreObra;
    }

    public void setNombreObra(String nombreObra) {
        this.nombreObra = nombreObra;
    }

    public String getDireccionObra() {
        return direccionObra;
    }

    public void setDireccionObra(String direccionObra) {
        this.direccionObra = direccionObra;
    }

    public String getDescripcionActividad() {
        return descripcionActividad;
    }

    public void setDescripcionActividad(String descripcionActividad) {
        this.descripcionActividad = descripcionActividad;
    }

    public String getCondicionesEspeciales() {
        return condicionesEspeciales;
    }

    public void setCondicionesEspeciales(String condicionesEspeciales) {
        this.condicionesEspeciales = condicionesEspeciales;
    }

    public String getEstadoSolicitud() {
        return estadoSolicitud;
    }

    public void setEstadoSolicitud(String estadoSolicitud) {
        this.estadoSolicitud = estadoSolicitud;
    }

    public String getMotivoCancelacion() {
        return motivoCancelacion;
    }

    public void setMotivoCancelacion(String motivoCancelacion) {
        this.motivoCancelacion = motivoCancelacion;
    }

    public ClienteEntidad getCliente() {
        return cliente;
    }

    public void setCliente(ClienteEntidad cliente) {
        this.cliente = cliente;
    }

    public PeriodoSolicitado getPeriodo() {
        return periodo;
    }

    public void setPeriodo(PeriodoSolicitado periodo) {
        this.periodo = periodo;
    }

    public List<EquipoSolicitadoEntidad> getEquiposSolicitados() {
        return equiposSolicitados;
    }

    public void setEquiposSolicitados(List<EquipoSolicitadoEntidad> equiposSolicitados) {
        this.equiposSolicitados = equiposSolicitados;
    }

    public List<RequerimientoTecnico> getRequerimientos() {
        return requerimientos;
    }

    public void setRequerimientos(List<RequerimientoTecnico> requerimientos) {
        this.requerimientos = requerimientos;
    }

    public List<RequisitoRenta> getRequisitos() {
        return requisitos;
    }

    public void setRequisitos(List<RequisitoRenta> requisitos) {
        this.requisitos = requisitos;
    }

    public UnidadFisica getUnidadSeleccionada() {
        return unidadSeleccionada;
    }

    public void setUnidadSeleccionada(UnidadFisica unidadSeleccionada) {
        this.unidadSeleccionada = unidadSeleccionada;
    }
}
