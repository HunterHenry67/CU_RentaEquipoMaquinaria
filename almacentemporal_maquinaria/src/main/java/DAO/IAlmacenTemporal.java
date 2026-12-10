/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package DAO;

import dominio.CancelacionEntidad;
import dominio.ClienteEntidad;
import dominio.ContratacionRentaEntidad;
import dominio.CotizacionEntidad;
import dominio.DecisionClienteEntidad;
import dominio.DetalleDanioEntidad;
import dominio.EquipoEntidad;
import dominio.EvaluacionTecnicaEntidad;
import dominio.MantenimientoEntidad;
import dominio.OcupacionUnidadEntidad;
import dominio.OrdenEntregaEntidad;
import dominio.RegistroDanioEntidad;
import dominio.SolicitudRentaEntidad;
import dominio.TrabajoMantenimientoEntidad;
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

    List<UnidadFisicaEntidad> consultarUnidades();

    List<OcupacionUnidadEntidad> consultarOcupaciones(Long idUnidad);

    EquipoEntidad buscarEquipoDeUnidad(Long idUnidad);

    RegistroDanioEntidad consultarReporte(Long idUnidad);

    RegistroDanioEntidad actualizarReporte(RegistroDanioEntidad reporte);

    List<DetalleDanioEntidad> consultarDanos(Long idRegistroDanio);

    DetalleDanioEntidad buscarDano(Long idDano);

    DetalleDanioEntidad actualizarDano(DetalleDanioEntidad dano);

    MantenimientoEntidad guardarMantenimiento(MantenimientoEntidad mantenimiento);

    TrabajoMantenimientoEntidad guardarTrabajo(TrabajoMantenimientoEntidad trabajo);
}
