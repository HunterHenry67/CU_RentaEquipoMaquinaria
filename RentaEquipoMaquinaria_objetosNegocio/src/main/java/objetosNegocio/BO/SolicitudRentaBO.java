/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.CancelacionDTO;
import DTO_negocio.RequisitoRentaDTO;
import DTO_negocio.SolicitudRentaDTO;
import dominio.SolicitudRentaEntidad;
import java.util.List;
import objetosNegocio.mappers.CancelacionMapper;
import objetosNegocio.mappers.RequisitoRentaMapper;
import objetosNegocio.mappers.SolicitudRentaMapper;

public class SolicitudRentaBO implements ISolicitudRentaBO {

    private final IAlmacenTemporal almacen;

    public SolicitudRentaBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    @Override
    public SolicitudRentaDTO registrarSolicitud(SolicitudRentaDTO solicitud) {
        if (solicitud == null || solicitud.getFolio() == null) {
            return null;
        }
        return SolicitudRentaMapper.aDTO(almacen.registrarSolicitud(SolicitudRentaMapper.aEntidad(solicitud)));
    }

    // La cancelación se guarda aparte; si la solicitud ya estaba guardada queda como cancelada
    @Override
    public boolean cancelarSolicitud(CancelacionDTO cancelacion) {
        if (cancelacion == null || cancelacion.getFolioSolicitud() == null) {
            return false;
        }
        almacen.registrarCancelacion(CancelacionMapper.aEntidad(cancelacion));
        SolicitudRentaEntidad guardada = almacen.buscarSolicitudPorFolio(cancelacion.getFolioSolicitud());
        if (guardada != null) {
            guardada.setEstadoSolicitud("CANCELADA");
            guardada.setMotivoCancelacion(cancelacion.getMotivo());
        }
        return true;
    }

    @Override
    public boolean descartarSolicitud(String folio) {
        return almacen.eliminarSolicitud(folio);
    }

    @Override
    public boolean registrarRequisitos(SolicitudRentaDTO solicitud, List<RequisitoRentaDTO> requisitos) {
        if (solicitud == null || solicitud.getFolio() == null) {
            return false;
        }
        SolicitudRentaEntidad entidad = SolicitudRentaMapper.aEntidad(solicitud);
        entidad.setRequisitos(RequisitoRentaMapper.aEntidadLista(requisitos));
        return almacen.registrarSolicitud(entidad) != null;
    }
}
