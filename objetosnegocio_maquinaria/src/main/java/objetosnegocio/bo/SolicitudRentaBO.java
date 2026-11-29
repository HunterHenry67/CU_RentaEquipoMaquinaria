package objetosnegocio.bo;

import almacentemporal.AlmacenTemporal;
import java.util.List;
import objetosdto.RequisitoRentaDTO;
import objetosdto.SolicitudRentaDTO;
import objetosnegocio.mappers.SolicitudRentaMapper;

/**
 * Las solicitudes de renta y sus requisitos. Por ahora se guardan en el almacén temporal, mientras
 * no haya persistencia real.
 */
public class SolicitudRentaBO implements ISolicitudRentaBO {

    private static SolicitudRentaBO instance;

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
        return SolicitudRentaMapper.toDTO(AlmacenTemporal.getInstance().registrarSolicitud(SolicitudRentaMapper.toEntity(solicitud)));
    }

    @Override
    public SolicitudRentaDTO consultarSolicitud(String folio) {
        return SolicitudRentaMapper.toDTO(AlmacenTemporal.getInstance().buscarSolicitudPorFolio(folio));
    }

    @Override
    public void actualizarSolicitud(SolicitudRentaDTO solicitud) {
        AlmacenTemporal.getInstance().actualizarSolicitud(SolicitudRentaMapper.toEntity(solicitud));
    }

    @Override
    public List<RequisitoRentaDTO> consultarRequisitos() {
        return AlmacenTemporal.getInstance().obtenerRequisitosRenta();
    }
}
