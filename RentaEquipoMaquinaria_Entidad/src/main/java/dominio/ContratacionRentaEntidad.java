/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author BALAMRUSH
 */
public class ContratacionRentaEntidad {
    private Long idContratacion;
    private String folioSolicitud;
    private LocalDate fechaFormalizacion;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Double tarifaAcordada;
    private Double depositoGarantia;
    private String estado;
    private String condicionesAcordadas;
    private ClienteEntidad cliente;
    private UnidadFisicaEntidad unidad;
    private List<AccesorioEntidad> accesorios = new ArrayList<>();
    private List<UnidadRentadaEntidad> unidadesRentadas = new ArrayList<>();
    private OrdenEntregaEntidad ordenEntrega;

    public ContratacionRentaEntidad() {
    }

    public Long getIdContratacion() {
        return idContratacion;
    }

    public void setIdContratacion(Long idContratacion) {
        this.idContratacion = idContratacion;
    }

    public String getFolioSolicitud() {
        return folioSolicitud;
    }

    public void setFolioSolicitud(String folioSolicitud) {
        this.folioSolicitud = folioSolicitud;
    }

    public LocalDate getFechaFormalizacion() {
        return fechaFormalizacion;
    }

    public void setFechaFormalizacion(LocalDate fechaFormalizacion) {
        this.fechaFormalizacion = fechaFormalizacion;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public Double getTarifaAcordada() {
        return tarifaAcordada;
    }

    public void setTarifaAcordada(Double tarifaAcordada) {
        this.tarifaAcordada = tarifaAcordada;
    }

    public Double getDepositoGarantia() {
        return depositoGarantia;
    }

    public void setDepositoGarantia(Double depositoGarantia) {
        this.depositoGarantia = depositoGarantia;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCondicionesAcordadas() {
        return condicionesAcordadas;
    }

    public void setCondicionesAcordadas(String condicionesAcordadas) {
        this.condicionesAcordadas = condicionesAcordadas;
    }

    public ClienteEntidad getCliente() {
        return cliente;
    }

    public void setCliente(ClienteEntidad cliente) {
        this.cliente = cliente;
    }

    public UnidadFisicaEntidad getUnidad() {
        return unidad;
    }

    public void setUnidad(UnidadFisicaEntidad unidad) {
        this.unidad = unidad;
    }

    public List<AccesorioEntidad> getAccesorios() {
        return accesorios;
    }

    public void setAccesorios(List<AccesorioEntidad> accesorios) {
        this.accesorios = accesorios;
    }

    public OrdenEntregaEntidad getOrdenEntrega() {
        return ordenEntrega;
    }

    public void setOrdenEntrega(OrdenEntregaEntidad ordenEntrega) {
        this.ordenEntrega = ordenEntrega;
    }
    
    
    

    public List<UnidadRentadaEntidad> getUnidadesRentadas() {
        return unidadesRentadas;
    }

    public void setUnidadesRentadas(List<UnidadRentadaEntidad> unidadesRentadas) {
        this.unidadesRentadas = unidadesRentadas;
    }
}
