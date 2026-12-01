/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package admContratacionRenta;

import objetosNegocio.BO.ClienteBO;
import objetosNegocio.BO.CotizacionBO;
import objetosNegocio.BO.EquipoBO;
import objetosNegocio.BO.SolicitudRentaBO;
import Excepciones.NegocioException;
import DAO.IAlmacenTemporal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import DTO_negocio.AccesorioDTO;
import DTO_negocio.ClienteDTO;
import DTO_negocio.CondicionesRentaDTO;
import DTO_negocio.ContratacionRentaDTO;
import DTO_negocio.CotizacionDTO;
import DTO_negocio.DecisionClienteDTO;
import DTO_negocio.DetalleCotizacionDTO;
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
import objetosNegocio.BO.IUnidadFisicaBO;
import objetosNegocio.BO.UnidadFisicaBO;
import DTO_negocio.OrdenEntregaDTO;

/**
 *
 * @author BALAMRUSH
 */
public class AdminContratacionRenta implements IAdminContratacionRenta {

    private GestorClientes gestorClientes;
    private GestorContratacion gestorContratacion;
    private GestorCotizacion gestorCotizacion;
    private GestorDisponibilidad gestorDisponibilidad;
    private GestorSolicitud gestorSolicitud;
    private GestorEvaluacion gestorEvaluacion;

    public AdminContratacionRenta(IAlmacenTemporal almacenTemp) {
        ClienteBO clienteBO = new ClienteBO(almacenTemp);
        SolicitudRentaBO solcitudBO = new SolicitudRentaBO(almacenTemp);
        EquipoBO equipoBO = new EquipoBO(almacenTemp);
        IUnidadFisicaBO unidadFisicaBO = new UnidadFisicaBO(almacenTemp);
        this.gestorClientes = new GestorClientes(clienteBO);
        this.gestorSolicitud = new GestorSolicitud(solcitudBO, equipoBO);
        this.gestorDisponibilidad = new GestorDisponibilidad(equipoBO, unidadFisicaBO);
        this.gestorEvaluacion = new GestorEvaluacion(equipoBO);
        this.gestorCotizacion = new GestorCotizacion(new CotizacionBO(almacenTemp));
        this.gestorContratacion = new GestorContratacion(almacenTemp, solcitudBO);
    }

    @Override
    public List<ClienteDTO> buscarCliente(String rfc, String nombre, String tipo, String telefono) {
        return gestorClientes.buscarPorFiltro(rfc, nombre, tipo, telefono);
    }

    @Override
    public boolean registrarClienteNuevo(ClienteDTO cliente) throws NegocioException {
        return gestorClientes.registrar(cliente);
    }

    @Override
    public List<EquipoDTO> buscarEquipo(String nombreEquipo) {
        return gestorDisponibilidad.buscarPorNombre(nombreEquipo);
    }

    @Override
    public SolicitudRentaDTO registrarSolcitud(SolicitudRentaDTO solicitud) throws NegocioException {
        SolicitudRentaDTO registrada = gestorSolicitud.registrar(solicitud);
        gestorEvaluacion.registrarSolicitud(registrada);
        return registrada;
    }

    @Override
    public ResultadoCancelacionDTO cancelarSolicitudRenta(String folio, String motivo) throws NegocioException {
        return gestorSolicitud.cancelar(folio, motivo);
    }

    @Override
    public boolean agregarEquipoSolicitud(String folio, EquipoSolicitadoDTO equipo) throws NegocioException {
        return gestorSolicitud.agregarEquipo(folio, equipo);
    }

    @Override
    public List<EquipoDTO> buscarEquipoCompatibles(RequerimientoTecnicoDTO requerimiento) {
        return gestorEvaluacion.buscarPorRequerimiento(requerimiento);
    }

    @Override
    public List<UnidadFisicaDTO> verificarDisponibilidadUnidades(EquipoDTO equipo, PeriodoSolicitadoDTO periodo) {
        return gestorDisponibilidad.consultarEstadosUnidades(equipo, periodo);
    }

    @Override
    public boolean registrarSeleccionAccesorios(SolicitudRentaDTO solicitud, List<AccesorioDTO> accesorios) throws NegocioException {
        if (solicitud == null) {
            throw new NegocioException("La solicitud de renta es obligatoria.");
        }
        return registrarSeleccionAccesorios(solicitud.getFolio(), accesorios);
    }

    @Override
    public boolean verificarRequisitosRenta(String folio, List<RequisitoRentaDTO> requisitos) throws NegocioException {
        SolicitudRentaDTO solicitud = gestorSolicitud.obtenerPorFolio(folio);
        if (!gestorSolicitud.puedeVerificarRequisitos(solicitud)) {
            throw new NegocioException("La solicitud todavía no está cotizada.");
        }
        return gestorSolicitud.registrarRequisitos(solicitud, requisitos);
    }

    @Override
    public boolean rechazarPropuestaRenta(SolicitudRentaDTO solicitud, DecisionClienteDTO motivo) throws NegocioException {
        return gestorContratacion.registrarDecision(solicitud.getFolio(), motivo);
    }

    @Override
    public boolean generarOrdenEntrega(SolicitudRentaDTO solicitud, ContratacionRentaDTO contratacion) throws NegocioException {
        OrdenEntregaDTO orden = gestorContratacion.construirOrden(
                contratacion,
                contratacion.getFechaInicio(),
                "08:00 - 12:00 hrs",
                solicitud.getDireccionObra()
        );
        if (orden == null) {
            return false;
        }
        if (gestorContratacion.guardarOrden(orden) != null) {
            return true;
        }
        contratacion.setOrdenEntrega(orden);
        return registrarContratacion(contratacion) != null;
    }

    @Override
    public ContratacionRentaDTO registrarContratacion(ContratacionRentaDTO contratacion) throws NegocioException {
        return gestorContratacion.registarContratacion(contratacion);
    }

    @Override
    public Map<EquipoDTO, String> buscarEquiposCompatibles(List<RequerimientoTecnicoDTO> requerimientos) throws NegocioException {
        return gestorEvaluacion.evaluarCatalogo(requerimientos);
    }

    @Override
    public List<EquipoDTO> buscarEquipoCompatibles(List<RequerimientoTecnicoDTO> requerimientos) throws NegocioException {
        return gestorEvaluacion.buscarCompatibles(requerimientos);
    }

    @Override
    public List<EquipoDTO> obtenerAccesoriosDisponibles(String folio) throws NegocioException {
        return gestorEvaluacion.obtenerAccesoriosDisponibles(folio);
    }

    @Override
    public boolean registrarSeleccionAccesorios(String folio, List<AccesorioDTO> accesorios) throws NegocioException {
        return gestorEvaluacion.agregarAccesorios(folio, accesorios);
    }

    @Override
    public List<AccesorioDTO> obtenerAccesoriosPropuestos(EquipoDTO equipo, List<AccesorioDTO> elegidos) {
        return gestorDisponibilidad.accesoriosPropuestos(equipo, elegidos);
    }

    @Override
    public CotizacionDTO generarCotizacion(String folio, EquipoDTO equipo, int dias, List<AccesorioDTO> accesorios) {
        return gestorCotizacion.calcularCotizacion(folio, equipo, dias, accesorios);
    }
}
