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
        if (cancelacion == null) {
            return false;
        }
        SolicitudRentaDTO solicitud = cancelacion.getSolicitud();
        if (solicitud == null && cancelacion.getFolio() != null) {
            solicitud = buscarPorFolio(cancelacion.getFolio());
        }
        String motivo = cancelacion.getMotivo();
        if (solicitud == null || solicitud.getCliente() == null || motivo == null || motivo.isBlank()) {
            return false;
        }
        if (solicitud.getFolio() == null) {
            solicitud.setFolio(cancelacion.getFolio());
        } else if (cancelacion.getFolio() != null && !solicitud.getFolio().equalsIgnoreCase(cancelacion.getFolio())) {
            return false;
        }
        SolicitudRentaDTO registrada = solicitud.getFolio() == null ? null : buscarPorFolio(solicitud.getFolio());
        SolicitudRentaDTO objetivo = registrada == null ? solicitud : registrada;
        String estado = objetivo.getEstadoSolicitud();
        if ("Formalizada".equalsIgnoreCase(estado) || "Cancelada".equalsIgnoreCase(estado) || "Rechazada".equalsIgnoreCase(estado)) {
            return false;
        }
        objetivo.setEstadoSolicitud("Cancelada");
        objetivo.setMotivoCancelacion(motivo.trim());
        if (registrada == null) {
            registrarSolicitud(objetivo);
        } else {
            actualizar(objetivo);
        }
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
