/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package BOs;

import objetosdto.CancelacionSolicitudDTO;
import objetosdto.SolicitudRentaDTO;

/**
 *
 * @author BALAMRUSH
 */
public interface ISolicitudRentaBO {

    public abstract SolicitudRentaDTO registrarSolicitud(SolicitudRentaDTO solicitud);

    public abstract boolean cancelarSolicitud(CancelacionSolicitudDTO cancelacion);
    
    public abstract SolicitudRentaDTO buscarPorFolio(String folio);
    
    public abstract void actualizar(SolicitudRentaDTO solicitud);
}
