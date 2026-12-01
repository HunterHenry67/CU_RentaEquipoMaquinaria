/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package admContratacionRenta;

import DTO_negocio.AccesorioDTO;
import DTO_negocio.ClienteDTO;
import DTO_negocio.CotizacionDTO;
import DTO_negocio.EquipoDTO;
import DTO_negocio.EquipoSolicitadoDTO;
import DTO_negocio.EvaluacionTecnicaDTO;
import DTO_negocio.OrdenEntregaDTO;
import DTO_negocio.PeriodoSolicitadoDTO;
import DTO_negocio.RequerimientoTecnicoDTO;
import DTO_negocio.RequisitoRentaDTO;
import DTO_negocio.ResultadoCancelacionDTO;
import DTO_negocio.ResultadoContratacionDTO;
import DTO_negocio.SolicitudRentaDTO;
import DTO_negocio.UnidadFisicaDTO;
import Excepciones.NegocioException;
import java.util.List;

/**
 * Lo que el subsistema de contratación de renta le ofrece a la presentación.
 */
public interface IAdminContratacionRenta {

    List<ClienteDTO> buscarCliente(String rfc, String nombre, String tipo, String telefono);

    boolean registrarClienteNuevo(ClienteDTO cliente) throws NegocioException;

    List<EquipoDTO> buscarEquipo(String nombreEquipo);

    ResultadoCancelacionDTO cancelarSolicitudRenta(String folio, String motivo) throws NegocioException;

    boolean agregarEquipoSolicitud(String folio, EquipoSolicitadoDTO equipo) throws NegocioException;

    List<EquipoDTO> buscarEquipoCompatibles(List<RequerimientoTecnicoDTO> requerimientos) throws NegocioException;

    boolean agregarEquipoEvaluacion(String folio, EquipoDTO equipo, boolean esRecomendado) throws NegocioException;

    List<EquipoDTO> obtenerAccesoriosDisponibles(String folio) throws NegocioException;

    List<UnidadFisicaDTO> verificarDisponibilidadUnidades(EquipoDTO equipo, PeriodoSolicitadoDTO periodo);

    boolean registrarSeleccionAccesorios(String folio, List<AccesorioDTO> accesorios) throws NegocioException;

    EvaluacionTecnicaDTO terminarEvaluacion(String folio) throws NegocioException;

    CotizacionDTO generarCotizacion(String folio) throws NegocioException;

    boolean verificarRequisitosRenta(String folio, List<RequisitoRentaDTO> requisitos) throws NegocioException;

    ResultadoContratacionDTO aceptarPropuestaRenta(String folio, UnidadFisicaDTO unidad, List<AccesorioDTO> accesorios) throws NegocioException;

    OrdenEntregaDTO rechazarPropuestaRenta(String folio, String motivo) throws NegocioException;

    SolicitudRentaDTO registrarSolicitudRenta(SolicitudRentaDTO solicitud) throws NegocioException;

    ResultadoContratacionDTO aceptarParcialPropuestaRenta(String folio, UnidadFisicaDTO unidad, List<AccesorioDTO> accesorios, String horario) throws NegocioException;
}
