/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DTO_negocio.CancelacionDTO;
import DTO_negocio.RequisitoRentaDTO;
import DTO_negocio.SolicitudRentaDTO;
import java.util.List;

public interface ISolicitudRentaBO {

    SolicitudRentaDTO registrarSolicitud(SolicitudRentaDTO solicitud);

    boolean cancelarSolicitud(CancelacionDTO cancelacion);

    boolean descartarSolicitud(String folio);

    boolean registrarRequisitos(SolicitudRentaDTO solicitud, List<RequisitoRentaDTO> requisitos);
}
