/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO_negocio;

import java.time.LocalDate;

public class CancelacionDTO implements java.io.Serializable {

    private String folioSolicitud;
    private String motivo;
    private LocalDate fechaCancelacion;

    public CancelacionDTO() {
    }

    public CancelacionDTO(String folioSolicitud, String motivo, LocalDate fechaCancelacion) {
        this.folioSolicitud = folioSolicitud;
        this.motivo = motivo;
        this.fechaCancelacion = fechaCancelacion;
    }

    public String getFolioSolicitud() {
        return folioSolicitud;
    }

    public void setFolioSolicitud(String folioSolicitud) {
        this.folioSolicitud = folioSolicitud;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public LocalDate getFechaCancelacion() {
        return fechaCancelacion;
    }

    public void setFechaCancelacion(LocalDate fechaCancelacion) {
        this.fechaCancelacion = fechaCancelacion;
    }
}
