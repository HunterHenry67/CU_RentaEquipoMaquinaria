/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO_negocio;

public class ResultadoContratacionDTO implements java.io.Serializable {

    private Boolean exito;
    private String mensaje;
    private CotizacionDTO cotizacion;

    public ResultadoContratacionDTO() {
    }

    public ResultadoContratacionDTO(Boolean exito, String mensaje, CotizacionDTO cotizacion) {
        this.exito = exito;
        this.mensaje = mensaje;
        this.cotizacion = cotizacion;
    }

    public Boolean getExito() {
        return exito;
    }

    public void setExito(Boolean exito) {
        this.exito = exito;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public CotizacionDTO getCotizacion() {
        return cotizacion;
    }

    public void setCotizacion(CotizacionDTO cotizacion) {
        this.cotizacion = cotizacion;
    }
}
