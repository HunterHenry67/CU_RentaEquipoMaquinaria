/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import dominio.ClienteEntidad;
import dominio.EquipoEntidad;
import dominio.SolicitudRentaEntidad;
import java.util.List;
import DTO_negocio.ContratacionRentaDTO;
import DTO_negocio.CotizacionDTO;
import DTO_negocio.DecisionClienteDTO;
import DTO_negocio.OrdenEntregaDTO;
import DTO_negocio.RequisitoRentaDTO;
import DTO_negocio.UnidadFisicaDTO;

/**
 * Almacén temporal: guarda la información mientras la aplicación está abierta, en lugar de la
 * base de datos. Solo registra, busca, consulta y actualiza DTO; no decide nada del negocio.
 *
 * @author BALAMRUSH
 */
public interface IAlmacenTemporal {

    // Clientes
    public abstract List<ClienteEntidad> obtenerClientes();

    public abstract List<ClienteEntidad> buscarClientes(String filtro, String texto);

    public abstract ClienteEntidad buscarClientePorId(Long idCliente);

    public abstract ClienteEntidad buscarClientePorRfc(String rfc);

    public abstract ClienteEntidad registrarCliente(ClienteEntidad cliente);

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

    public abstract List<CotizacionDTO> obtenerCotizaciones();

    public abstract ContratacionRentaDTO registrarContratacion(ContratacionRentaDTO contratacion);

    public abstract ContratacionRentaDTO buscarContratacionPorFolio(String folio);

    public abstract List<ContratacionRentaDTO> obtenerContrataciones();

    // Requisitos de la renta
    public abstract List<RequisitoRentaDTO> obtenerRequisitosRenta();
    
    public abstract void actualizarContratacion(ContratacionRentaDTO contratacion);
    
    public void guardarDecision(DecisionClienteDTO decision);
    public void guardarContratacion(ContratacionRentaDTO contratacion);
    public void guardarOrdenEntrega(OrdenEntregaDTO orden);

}
