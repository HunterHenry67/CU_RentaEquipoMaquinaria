/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Subsistema;

import Excepciones.NegocioException;
import java.util.List;
import java.util.Map;
import objetosdto.AccesorioDTO;
import objetosdto.ClienteDTO;
import objetosdto.ContratacionRentaDTO;
import objetosdto.CotizacionDTO;
import objetosdto.DecisionClienteDTO;
import objetosdto.EquipoDTO;
import objetosdto.EquipoSolicitadoDTO;
import objetosdto.EvaluacionTecnicaDTO;
import objetosdto.PeriodoSolicitadoDTO;
import objetosdto.OrdenEntregaDTO;
import objetosdto.RequerimientoTecnicoDTO;
import objetosdto.RequisitoRentaDTO;
import objetosdto.ResultadoCancelacionDTO;
import objetosdto.SolicitudRentaDTO;
import objetosdto.UnidadFisicaDTO;

/**
 *
 * @author BALAMRUSH
 */
public interface IAdminContratacionRenta {

    public abstract List<ClienteDTO> buscarCliente(String rfc, String nombre, String tipo, String telefono);

    public abstract boolean registrarClienteNuevo(ClienteDTO cliente) throws NegocioException;
    
    public abstract List<EquipoDTO> buscarEquipo(String nombreEquipo);

    public abstract SolicitudRentaDTO registrarSolcitud(SolicitudRentaDTO solicitud) throws NegocioException;
    
    public abstract SolicitudRentaDTO validarSolicitudRenta(String idSolicitud) throws NegocioException;

    public abstract ResultadoCancelacionDTO cancelarSolicitudRenta(String folio, String motivo) throws NegocioException;

    public abstract ResultadoCancelacionDTO cancelarBorrador(SolicitudRentaDTO solicitud) throws NegocioException;

    public abstract boolean agregarEquipoSolicitud(String folio, EquipoSolicitadoDTO equipo) throws NegocioException;

    public abstract List<EquipoDTO> buscarEquipoCompatibles(RequerimientoTecnicoDTO requerimiento);

    public abstract boolean evaluarRequerimiento(EvaluacionTecnicaDTO evaluacionTecnica);

    public abstract List<AccesorioDTO> obtenerAccesoriosDisponibles();

    public abstract List<UnidadFisicaDTO> verificarDisponibilidadUnidades(EquipoDTO equipo, PeriodoSolicitadoDTO periodo);

    public abstract boolean registrarSeleccionAccesorios(SolicitudRentaDTO solicitud, List<AccesorioDTO> accesorios) throws NegocioException;

    public abstract CotizacionDTO generarCotizacion(String folio) throws NegocioException;

    public abstract boolean verificarRequisitosRenta(String folio, List<RequisitoRentaDTO> requisitos) throws NegocioException;

    public abstract boolean aceptarPropuestaRenta(SolicitudRentaDTO solicitud, CotizacionDTO cotizacion) throws NegocioException;

    public abstract boolean rechazarPropuestaRenta(SolicitudRentaDTO solicitud, DecisionClienteDTO motivo) throws NegocioException;

    public abstract boolean generarOrdenEntrega(SolicitudRentaDTO solicitud, ContratacionRentaDTO contratacion) throws NegocioException;

    public abstract EquipoSolicitadoDTO recuperarEquipoSeleccionado();
    
    public abstract ContratacionRentaDTO registrarContratacion(ContratacionRentaDTO contratacion)throws NegocioException;

    public abstract Map<EquipoDTO, String> buscarEquiposCompatibles(List<RequerimientoTecnicoDTO> requerimientos) throws NegocioException;

    public abstract List<EquipoDTO> buscarEquipoCompatibles(List<RequerimientoTecnicoDTO> requerimientos) throws NegocioException;

    public abstract boolean agregarEquipoEvaluacion(String folio, EquipoDTO equipo, boolean esRecomendado) throws NegocioException;

    public abstract List<EquipoDTO> obtenerAccesoriosDisponibles(String folio) throws NegocioException;

    public abstract boolean registrarSeleccionAccesorios(String folio, List<AccesorioDTO> accesorios) throws NegocioException;

    public abstract EvaluacionTecnicaDTO terminarEvaluacion(String folio) throws NegocioException;

    public abstract void guardarEvaluacionFormalizada(SolicitudRentaDTO solicitud);

    public abstract List<AccesorioDTO> obtenerAccesoriosPropuestos(EquipoDTO equipo, List<AccesorioDTO> elegidos);

    public abstract boolean estaDisponible(UnidadFisicaDTO unidad);

    public abstract UnidadFisicaDTO ocuparUnidad(UnidadFisicaDTO unidad, PeriodoSolicitadoDTO periodo) throws NegocioException;

    public abstract double tarifaDiaria(EquipoDTO equipo);

    public abstract CotizacionDTO generarCotizacion(String folio, EquipoDTO equipo, int dias, List<AccesorioDTO> accesorios);

    public abstract Double depositoGarantia(List<RequisitoRentaDTO> requisitos);

    public abstract List<AccesorioDTO> accesoriosAceptados(String tipoDecision, List<AccesorioDTO> propuestos);

    public abstract String estadoContratacion(String tipoDecision);

    public abstract OrdenEntregaDTO crearOrdenEntrega(SolicitudRentaDTO solicitud, ContratacionRentaDTO contratacion) throws NegocioException;
        
    
}
