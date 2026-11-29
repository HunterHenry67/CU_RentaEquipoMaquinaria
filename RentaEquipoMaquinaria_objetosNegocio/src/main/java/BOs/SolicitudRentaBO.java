/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BOs;

import Entidades.SolicitudRentaEntidad;
import Mappers.SolicitudRentaMapper;
import almacentemporal.IAlmacenTemporal;
import objetosdto.CancelacionSolicitudDTO;
import objetosdto.SolicitudRentaDTO;

/**
 *
 * @author BALAMRUSH
 */
public class SolicitudRentaBO implements ISolicitudRentaBO{

    private IAlmacenTemporal almacenTemporal;
    
    public SolicitudRentaBO(IAlmacenTemporal almacneTemporal){
        this.almacenTemporal = almacneTemporal;
    }
    
    @Override
    public SolicitudRentaDTO registrarSolicitud(SolicitudRentaDTO solicitud) {
        SolicitudRentaEntidad entidad = SolicitudRentaMapper.aEntidad(solicitud);
        return SolicitudRentaMapper.aDTO(almacenTemporal.registrarSolicitud(entidad));
    }

    @Override
    public boolean cancelarSolicitud(CancelacionSolicitudDTO cancelacion) {
        SolicitudRentaEntidad entidad = SolicitudRentaMapper.aEntidad(cancelacion.getSolicitud());
        almacenTemporal.registrarSolicitud(entidad);
        return true;
    }

    @Override
    public SolicitudRentaDTO buscarPorFolio(String folio) {
        return SolicitudRentaMapper.aDTO(almacenTemporal.buscarSolicitudPorFolio(folio));
    }

    @Override
    public void actualizar(SolicitudRentaDTO solicitud) {
        almacenTemporal.actualizarSolicitud(SolicitudRentaMapper.aEntidad(solicitud));
    }
    
}
