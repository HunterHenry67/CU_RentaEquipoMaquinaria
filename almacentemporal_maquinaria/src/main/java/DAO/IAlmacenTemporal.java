/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package DAO;

import dominio.AccesorioEntidad;
import dominio.CancelacionEntidad;
import dominio.CargosAdicionalesEntidad;
import dominio.ClienteEntidad;
import dominio.CondicionesEquipoEntidad;
import dominio.ContratacionRentaEntidad;
import dominio.CotizacionEntidad;
import dominio.DecisionClienteEntidad;
import dominio.DevolucionEntidad;
import dominio.EquipoEntidad;
import dominio.EvaluacionTecnicaEntidad;
import dominio.OrdenEntregaEntidad;
import dominio.SolicitudRentaEntidad;
import dominio.UnidadFisicaEntidad;
import java.util.List;

/**
 * Almacén temporal del caso de uso. Solo guarda entidades del dominio; los objetos de negocio lo usan y convierten
 * con los mappers.
 */
public interface IAlmacenTemporal {

    List<ClienteEntidad> obtenerClientes();

    ClienteEntidad buscarClientePorRfc(String rfc);

    ClienteEntidad registrarCliente(ClienteEntidad cliente);

    List<EquipoEntidad> obtenerCatalogoEquipo();

    List<EquipoEntidad> buscarEquipos(String texto);

    EquipoEntidad buscarEquipoPorId(Long idEquipo);

    List<UnidadFisicaEntidad> obtenerUnidadesDeEquipo(Long idEquipo);

    UnidadFisicaEntidad buscarUnidadPorId(Long idUnidad);

    void actualizarUnidad(UnidadFisicaEntidad unidad);

    SolicitudRentaEntidad registrarSolicitud(SolicitudRentaEntidad solicitud);

    SolicitudRentaEntidad buscarSolicitudPorFolio(String folio);

    boolean eliminarSolicitud(String folio);

    CancelacionEntidad registrarCancelacion(CancelacionEntidad cancelacion);

    EvaluacionTecnicaEntidad registrarEvaluacion(String folio, EvaluacionTecnicaEntidad evaluacion);

    boolean eliminarEvaluacion(String folio);

    CotizacionEntidad registrarCotizacion(CotizacionEntidad cotizacion);

    boolean eliminarCotizacion(String folio);

    DecisionClienteEntidad registrarDecision(String folio, DecisionClienteEntidad decision);

    ContratacionRentaEntidad registrarContratacion(ContratacionRentaEntidad contratacion);

    boolean eliminarContratacion(Long idContratacion);

    OrdenEntregaEntidad registrarOrden(Long idContratacion, OrdenEntregaEntidad orden);

    OrdenEntregaEntidad registrarOrdenRechazo(String folio, OrdenEntregaEntidad orden);

    List<ContratacionRentaEntidad> consultarContrataciones();

    boolean actualizarEstadoContratacion(Long idContratacion, String estado);

    boolean actualizarEstadoUnidad(Long idUnidad, String estado);

    boolean reintegrarAccesorios(List<AccesorioEntidad> accesorios);

    DevolucionEntidad guardarDevolucion(DevolucionEntidad devolucion);

    CondicionesEquipoEntidad guardarCondiciones(String folio, CondicionesEquipoEntidad condicionesEquipo);

    CargosAdicionalesEntidad guardarCargos(String folio, CargosAdicionalesEntidad cargosAdicionales);
}
