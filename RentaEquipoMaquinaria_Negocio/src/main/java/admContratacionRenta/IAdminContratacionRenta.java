/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package admContratacionRenta;

import Excepciones.NegocioException;
import java.util.List;
import java.util.Map;
import DTO_negocio.AccesorioDTO;
import DTO_negocio.ClienteDTO;
import DTO_negocio.ContratacionRentaDTO;
import DTO_negocio.CotizacionDTO;
import DTO_negocio.DecisionClienteDTO;
import DTO_negocio.EquipoDTO;
import DTO_negocio.EquipoSolicitadoDTO;
import DTO_negocio.EvaluacionTecnicaDTO;
import DTO_negocio.PeriodoSolicitadoDTO;
import DTO_negocio.OrdenEntregaDTO;
import DTO_negocio.RequerimientoTecnicoDTO;
import DTO_negocio.RequisitoRentaDTO;
import DTO_negocio.ResultadoCancelacionDTO;
import DTO_negocio.SolicitudRentaDTO;
import DTO_negocio.UnidadFisicaDTO;

/**
 *
 * @author BALAMRUSH
 */
public interface IAdminContratacionRenta {

    public abstract List<ClienteDTO> buscarCliente(String rfc, String nombre, String tipo, String telefono);

    public abstract boolean registrarClienteNuevo(ClienteDTO cliente) throws NegocioException;
    
    public abstract List<EquipoDTO> buscarEquipo(String nombreEquipo);

    public abstract SolicitudRentaDTO registrarSolcitud(SolicitudRentaDTO solicitud) throws NegocioException;

    public abstract ResultadoCancelacionDTO cancelarSolicitudRenta(String folio, String motivo) throws NegocioException;

    public abstract boolean agregarEquipoSolicitud(String folio, EquipoSolicitadoDTO equipo) throws NegocioException;

    public abstract List<EquipoDTO> buscarEquipoCompatibles(RequerimientoTecnicoDTO requerimiento);

    public abstract List<UnidadFisicaDTO> verificarDisponibilidadUnidades(EquipoDTO equipo, PeriodoSolicitadoDTO periodo);

    public abstract boolean registrarSeleccionAccesorios(SolicitudRentaDTO solicitud, List<AccesorioDTO> accesorios) throws NegocioException;

    public abstract boolean verificarRequisitosRenta(String folio, List<RequisitoRentaDTO> requisitos) throws NegocioException;

    public abstract boolean rechazarPropuestaRenta(SolicitudRentaDTO solicitud, DecisionClienteDTO motivo) throws NegocioException;

    public abstract boolean generarOrdenEntrega(SolicitudRentaDTO solicitud, ContratacionRentaDTO contratacion) throws NegocioException;
    
    public abstract ContratacionRentaDTO registrarContratacion(ContratacionRentaDTO contratacion)throws NegocioException;

    public abstract Map<EquipoDTO, String> buscarEquiposCompatibles(List<RequerimientoTecnicoDTO> requerimientos) throws NegocioException;

    public abstract List<EquipoDTO> buscarEquipoCompatibles(List<RequerimientoTecnicoDTO> requerimientos) throws NegocioException;

    public abstract List<EquipoDTO> obtenerAccesoriosDisponibles(String folio) throws NegocioException;

    public abstract boolean registrarSeleccionAccesorios(String folio, List<AccesorioDTO> accesorios) throws NegocioException;

    public abstract List<AccesorioDTO> obtenerAccesoriosPropuestos(EquipoDTO equipo, List<AccesorioDTO> elegidos);

    public abstract CotizacionDTO generarCotizacion(String folio, EquipoDTO equipo, int dias, List<AccesorioDTO> accesorios);
            
}
