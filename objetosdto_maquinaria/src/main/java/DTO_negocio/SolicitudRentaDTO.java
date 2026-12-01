/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO_negocio;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SolicitudRentaDTO implements java.io.Serializable {

    private Long idSolicitud;
    private String folio;
    private LocalDate fechaSolicitud;
    private String nombreObra;
    private String direccionObra;
    private String descripcionActividad;
    private String condicionesEspeciales;
    private String estadoSolicitud;
    private ClienteDTO cliente;
    private PeriodoSolicitadoDTO periodo;
    private List<EquipoSolicitadoDTO> equiposSolicitados = new ArrayList<>();
    private List<RequerimientoTecnicoDTO> requerimientos = new ArrayList<>();
    private List<RequisitoRentaDTO> requisitos = new ArrayList<>();
    private EquipoDTO equipoPropuesto;
    private List<AccesorioDTO> accesoriosPropuestos = new ArrayList<>();
    private UnidadFisicaDTO unidad;
    private List<AccesorioDTO> accesoriosAceptados = new ArrayList<>();

    public SolicitudRentaDTO() {
    }

    public SolicitudRentaDTO(Long idSolicitud, String folio, LocalDate fechaSolicitud, String nombreObra, String direccionObra, String descripcionActividad, String condicionesEspeciales, String estadoSolicitud, ClienteDTO cliente, PeriodoSolicitadoDTO periodo, List<EquipoSolicitadoDTO> equiposSolicitados, List<RequerimientoTecnicoDTO> requerimientos, List<RequisitoRentaDTO> requisitos, EquipoDTO equipoPropuesto, List<AccesorioDTO> accesoriosPropuestos, UnidadFisicaDTO unidad, List<AccesorioDTO> accesoriosAceptados) {
        this.idSolicitud = idSolicitud;
        this.folio = folio;
        this.fechaSolicitud = fechaSolicitud;
        this.nombreObra = nombreObra;
        this.direccionObra = direccionObra;
        this.descripcionActividad = descripcionActividad;
        this.condicionesEspeciales = condicionesEspeciales;
        this.estadoSolicitud = estadoSolicitud;
        this.cliente = cliente;
        this.periodo = periodo;
        this.equiposSolicitados = equiposSolicitados;
        this.requerimientos = requerimientos;
        this.requisitos = requisitos;
        this.equipoPropuesto = equipoPropuesto;
        this.accesoriosPropuestos = accesoriosPropuestos;
        this.unidad = unidad;
        this.accesoriosAceptados = accesoriosAceptados;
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

    public ClienteDTO getCliente() {
        return cliente;
    }

    public void setCliente(ClienteDTO cliente) {
        this.cliente = cliente;
    }

    public PeriodoSolicitadoDTO getPeriodo() {
        return periodo;
    }

    public void setPeriodo(PeriodoSolicitadoDTO periodo) {
        this.periodo = periodo;
    }

    public List<EquipoSolicitadoDTO> getEquiposSolicitados() {
        return equiposSolicitados;
    }

    public void setEquiposSolicitados(List<EquipoSolicitadoDTO> equiposSolicitados) {
        this.equiposSolicitados = equiposSolicitados;
    }

    public List<RequerimientoTecnicoDTO> getRequerimientos() {
        return requerimientos;
    }

    public void setRequerimientos(List<RequerimientoTecnicoDTO> requerimientos) {
        this.requerimientos = requerimientos;
    }

    public List<RequisitoRentaDTO> getRequisitos() {
        return requisitos;
    }

    public void setRequisitos(List<RequisitoRentaDTO> requisitos) {
        this.requisitos = requisitos;
    }

    public EquipoDTO getEquipoPropuesto() {
        return equipoPropuesto;
    }

    public void setEquipoPropuesto(EquipoDTO equipoPropuesto) {
        this.equipoPropuesto = equipoPropuesto;
    }

    public List<AccesorioDTO> getAccesoriosPropuestos() {
        return accesoriosPropuestos;
    }

    public void setAccesoriosPropuestos(List<AccesorioDTO> accesoriosPropuestos) {
        this.accesoriosPropuestos = accesoriosPropuestos;
    }

    public UnidadFisicaDTO getUnidad() {
        return unidad;
    }

    public void setUnidad(UnidadFisicaDTO unidad) {
        this.unidad = unidad;
    }

    public List<AccesorioDTO> getAccesoriosAceptados() {
        return accesoriosAceptados;
    }

    public void setAccesoriosAceptados(List<AccesorioDTO> accesoriosAceptados) {
        this.accesoriosAceptados = accesoriosAceptados;
    }
}
