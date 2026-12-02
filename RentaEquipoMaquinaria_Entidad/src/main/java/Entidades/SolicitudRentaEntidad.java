/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author BALAMRUSH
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
    private PeriodoSolicitadoEntidad periodo;
    private UnidadFisicaEntidad unidadSeleccionada;
    private List<AccesorioEntidad> accesoriosAceptados = new ArrayList<>();
    private List<EquipoSolicitadoEntidad> equiposSolicitados = new ArrayList<>();
    private List<RequerimientoTecnicoEntidad> requerimientos = new ArrayList<>();
    private List<RequisitosRentaEntidad> requisitos = new ArrayList<>();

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

    public List<EquipoSolicitadoEntidad> getEquiposSolicitados() {
        return equiposSolicitados;
    }

    public void setEquiposSolicitados(List<EquipoSolicitadoEntidad> equiposSolicitados) {
        this.equiposSolicitados = equiposSolicitados;
    }

    public List<RequerimientoTecnicoEntidad> getRequerimientos() {
        return requerimientos;
    }

    public void setRequerimientos(List<RequerimientoTecnicoEntidad> requerimientos) {
        this.requerimientos = requerimientos;
    }

    public List<RequisitosRentaEntidad> getRequisitos() {
        return requisitos;
    }

    public void setRequisitos(List<RequisitosRentaEntidad> requisitos) {
        this.requisitos = requisitos;
    }

    public PeriodoSolicitadoEntidad getPeriodo() {
        return periodo;
    }

    public void setPeriodo(PeriodoSolicitadoEntidad periodo) {
        this.periodo = periodo;
    }

    public UnidadFisicaEntidad getUnidadSeleccionada() {
        return unidadSeleccionada;
    }

    public void setUnidadSeleccionada(UnidadFisicaEntidad unidadSeleccionada) {
        this.unidadSeleccionada = unidadSeleccionada;
    }

    public List<AccesorioEntidad> getAccesoriosAceptados() {
        return accesoriosAceptados;
    }

    public void setAccesoriosAceptados(List<AccesorioEntidad> accesoriosAceptados) {
        this.accesoriosAceptados = accesoriosAceptados;
    }

    
    
    
    
    
}
