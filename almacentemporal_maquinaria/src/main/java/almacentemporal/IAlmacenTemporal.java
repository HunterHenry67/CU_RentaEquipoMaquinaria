package almacentemporal;

import Entidades.ClienteEntidad;
import Entidades.EquipoEntidad;
import Entidades.SolicitudRentaEntidad;
import java.util.List;
import objetosdto.ContratacionRentaDTO;
import objetosdto.CotizacionDTO;
import objetosdto.OrdenEntregaDTO;
import objetosdto.RequisitoRentaDTO;
import objetosdto.UnidadFisicaDTO;

/**
 * Almacén temporal: guarda la información mientras la aplicación está abierta, en lugar de la
 * base de datos. Solo registra, busca, consulta y actualiza datos; no decide nada del negocio.
 *
 * @author BALAMRUSH
 */
public interface IAlmacenTemporal {

    // Clientes
    public abstract List<ClienteEntidad> obtenerClientes();

    public abstract List<ClienteEntidad> buscarClientes(String filtro, String texto);

    public abstract ClienteEntidad buscarClientePorRfc(String rfc);

    public abstract ClienteEntidad registrarCliente(ClienteEntidad cliente);

    public abstract void actualizarCliente(ClienteEntidad cliente);

    // Equipos y unidades
    public abstract List<EquipoEntidad> obtenerCatalogoEquipo();

    public abstract List<EquipoEntidad> buscarEquipos(String texto);

    public abstract EquipoEntidad buscarEquipoPorId(Long idEquipo);

    public abstract List<UnidadFisicaDTO> obtenerUnidadesDeEquipo(Long idEquipo);

    public abstract UnidadFisicaDTO buscarUnidadPorId(Long idUnidad);

    public abstract void actualizarUnidad(UnidadFisicaDTO unidad);

    // Solicitudes
    public abstract String siguienteFolio();

    public abstract SolicitudRentaEntidad registrarSolicitud(SolicitudRentaEntidad solicitud);

    public abstract void actualizarSolicitud(SolicitudRentaEntidad solicitud);

    public abstract SolicitudRentaEntidad buscarSolicitudPorFolio(String folio);

    public abstract List<SolicitudRentaEntidad> obtenerSolicitudes();

    // Cotizaciones y contrataciones
    public abstract CotizacionDTO registrarCotizacion(CotizacionDTO cotizacion);

    public abstract void actualizarCotizacion(CotizacionDTO cotizacion);

    public abstract CotizacionDTO buscarCotizacionPorFolio(String folio);

    public abstract ContratacionRentaDTO registrarContratacion(ContratacionRentaDTO contratacion);

    public abstract ContratacionRentaDTO buscarContratacionPorFolio(String folio);

    public abstract List<ContratacionRentaDTO> obtenerContrataciones();

    public abstract OrdenEntregaDTO registrarOrdenEntrega(OrdenEntregaDTO orden);

    // Requisitos de la renta
    public abstract List<RequisitoRentaDTO> obtenerRequisitosRenta();

}
