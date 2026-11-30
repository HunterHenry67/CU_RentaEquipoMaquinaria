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
 * @author rafaelgb
 */
public class CotizacionEntidad {

    private Long idCotizacion;
    private String folioSolicitud;
    private LocalDate fechaEmision;
    private LocalDate vigencia;
    private Double subtotal;
    private Double iva;
    private Double total;
    private Double depositoGarantia;
    private List<DetalleCotizacionEntidad> detalles = new ArrayList<>();

    public CotizacionEntidad() {
    }

    public CotizacionEntidad(Long idCotizacion, String folioSolicitud, LocalDate fechaEmision, LocalDate vigencia, Double subtotal,
            Double iva, Double total, Double depositoGarantia, List<DetalleCotizacionEntidad> detalles) {
        this.idCotizacion = idCotizacion;
        this.folioSolicitud = folioSolicitud;
        this.fechaEmision = fechaEmision;
        this.vigencia = vigencia;
        this.subtotal = subtotal;
        this.iva = iva;
        this.total = total;
        this.depositoGarantia = depositoGarantia;
        this.detalles = detalles;
    }

    public Long getIdCotizacion() {
        return idCotizacion;
    }

    public void setIdCotizacion(Long idCotizacion) {
        this.idCotizacion = idCotizacion;
    }

    public String getFolioSolicitud() {
        return folioSolicitud;
    }

    public void setFolioSolicitud(String folioSolicitud) {
        this.folioSolicitud = folioSolicitud;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public LocalDate getVigencia() {
        return vigencia;
    }

    public void setVigencia(LocalDate vigencia) {
        this.vigencia = vigencia;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }

    public Double getIva() {
        return iva;
    }

    public void setIva(Double iva) {
        this.iva = iva;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public Double getDepositoGarantia() {
        return depositoGarantia;
    }

    public void setDepositoGarantia(Double depositoGarantia) {
        this.depositoGarantia = depositoGarantia;
    }

    public List<DetalleCotizacionEntidad> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleCotizacionEntidad> detalles) {
        this.detalles = detalles;
    }

}
