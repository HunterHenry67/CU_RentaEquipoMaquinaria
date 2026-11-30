package objetosnegocio.bo;

import almacentemporal.AlmacenTemporal;
import java.util.List;
import objetosdto.RequisitoRentaDTO;
import objetosdto.SolicitudRentaDTO;

/**
 * Las solicitudes de renta y sus requisitos. Por ahora se guardan en el almacén temporal, mientras
 * no haya persistencia real.
 */
public class SolicitudRentaBO implements ISolicitudRentaBO {

    private static SolicitudRentaBO instance;
    private final BOs.ISolicitudRentaBO solicitudBO = new BOs.SolicitudRentaBO(AlmacenTemporal.getInstance());

    private SolicitudRentaBO() {
    }

    public static SolicitudRentaBO getInstance() {
        if (instance == null) {
            instance = new SolicitudRentaBO();
        }
        return instance;
    }

    @Override
    public String siguienteFolio() {
        return AlmacenTemporal.getInstance().siguienteFolio();
    }

    @Override
    public SolicitudRentaDTO guardarSolicitud(SolicitudRentaDTO solicitud) {
        return solicitudBO.registrarSolicitud(solicitud);
    }

    @Override
    public boolean cancelarSolicitud(objetosdto.CancelacionSolicitudDTO cancelacion) {
        return solicitudBO.cancelarSolicitud(cancelacion);
    }

    @Override
    public SolicitudRentaDTO consultarSolicitud(String folio) {
        return solicitudBO.buscarPorFolio(folio);
    }

    @Override
    public void actualizarSolicitud(SolicitudRentaDTO solicitud) {
        solicitudBO.actualizar(solicitud);
    }

    @Override
    public List<RequisitoRentaDTO> consultarRequisitos() {
        return AlmacenTemporal.getInstance().obtenerRequisitosRenta();
    }
}
