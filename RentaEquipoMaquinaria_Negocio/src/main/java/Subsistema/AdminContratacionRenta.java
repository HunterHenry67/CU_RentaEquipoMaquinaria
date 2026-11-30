/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Subsistema;

import BOs.ClienteBO;
import BOs.CotizacionBO;
import BOs.EquipoBO;
import BOs.SolicitudRentaBO;
import Excepciones.NegocioException;
import almacentemporal.IAlmacenTemporal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import objetosdto.AccesorioDTO;
import objetosdto.ClienteDTO;
import objetosdto.CondicionesRentaDTO;
import objetosdto.ContratacionRentaDTO;
import objetosdto.CotizacionDTO;
import objetosdto.DecisionClienteDTO;
import objetosdto.DetalleCotizacionDTO;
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
import BOs.IUnidadFisicaBO;
import BOs.UnidadFisicaBO;
import objetosdto.OrdenEntregaDTO;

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
    public SolicitudRentaDTO validarSolicitudRenta(String idSolicitud) throws NegocioException {
        return gestorSolicitud.buscarPorId(idSolicitud);
    }

    @Override
    public ResultadoCancelacionDTO cancelarSolicitudRenta(String folio, String motivo) throws NegocioException {
        return gestorSolicitud.cancelar(folio, motivo);
    }

    @Override
    public ResultadoCancelacionDTO cancelarBorrador(SolicitudRentaDTO solicitud) throws NegocioException {
        return gestorSolicitud.cancelarBorrador(solicitud);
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
    public boolean evaluarRequerimiento(EvaluacionTecnicaDTO evaluacionTecnica) {
        return gestorEvaluacion.evaluacionValida(evaluacionTecnica);
    }

    @Override
    public List<AccesorioDTO> obtenerAccesoriosDisponibles() {
        return gestorEvaluacion.obtenerAccesoriosDisponiblesActuales();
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
    public CotizacionDTO generarCotizacion(String folio) throws NegocioException {
        SolicitudRentaDTO solicitud = gestorSolicitud.obtenerPorFolio(folio);
        if (!gestorSolicitud.puedeCotizarse(solicitud)) {
            throw new NegocioException("La solicitud no tiene propuesta o ya no se puede cotizar.");
        }
        EquipoDTO recomendado = solicitud.getEquiposSolicitados().get(0).getEvaluacion().getRecomendado();
        CondicionesRentaDTO condiciones = gestorCotizacion.determinarCondiciones(recomendado, solicitud.getPeriodo(), recomendado.getAccesorios());
        List<DetalleCotizacionDTO> detalles = gestorCotizacion.calcularDetalle(condiciones);
        CotizacionDTO cotizacion = gestorCotizacion.calcularTotal(detalles);
        Double deposito = null;
        for (RequisitoRentaDTO requisito : gestorSolicitud.determinarRequisitos(solicitud)) {
            if (requisito.getMonto() != null) {
                deposito = requisito.getMonto();
            }
        }
        cotizacion.setDepositoGarantia(deposito);
        cotizacion = gestorCotizacion.guardar(solicitud.getFolio(), cotizacion);
        gestorSolicitud.actualizarEstado(solicitud.getFolio(), "COTIZADA");
        return cotizacion;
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
    public boolean aceptarPropuestaRenta(SolicitudRentaDTO solicitud, CotizacionDTO cotizacion) throws NegocioException {
        boolean decisionGuardada = gestorContratacion.registrarDecision(solicitud.getFolio(), cotizacion.getDecision());
    if (!decisionGuardada) {
        return false;
    }
    return gestorContratacion.crearContratacion(solicitud.getFolio(), solicitud.getUnidadSeleccionada()) != null;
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
    public EquipoSolicitadoDTO recuperarEquipoSeleccionado() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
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
    public boolean agregarEquipoEvaluacion(String folio, EquipoDTO equipo, boolean esRecomendado) throws NegocioException {
        return gestorEvaluacion.agregarEquipo(folio, equipo, esRecomendado);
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
    public EvaluacionTecnicaDTO terminarEvaluacion(String folio) throws NegocioException {
        return gestorEvaluacion.terminar(folio);
    }

    @Override
    public void guardarEvaluacionFormalizada(SolicitudRentaDTO solicitud) {
        gestorSolicitud.guardarSolicitudFormalizada(solicitud);
    }

    @Override
    public List<AccesorioDTO> obtenerAccesoriosPropuestos(EquipoDTO equipo, List<AccesorioDTO> elegidos) {
        return gestorDisponibilidad.accesoriosPropuestos(equipo, elegidos);
    }

    @Override
    public boolean estaDisponible(UnidadFisicaDTO unidad) {
        return gestorDisponibilidad.estaDisponible(unidad);
    }

    @Override
    public UnidadFisicaDTO ocuparUnidad(UnidadFisicaDTO unidad, PeriodoSolicitadoDTO periodo) throws NegocioException {
        return gestorDisponibilidad.ocupar(unidad, periodo);
    }

    @Override
    public double tarifaDiaria(EquipoDTO equipo) {
        return gestorCotizacion.tarifaDiaria(equipo);
    }

    @Override
    public CotizacionDTO generarCotizacion(String folio, EquipoDTO equipo, int dias, List<AccesorioDTO> accesorios) {
        return gestorCotizacion.calcularCotizacion(folio, equipo, dias, accesorios);
    }

    @Override
    public Double depositoGarantia(List<RequisitoRentaDTO> requisitos) {
        return gestorCotizacion.depositoGarantia(requisitos);
    }

    @Override
    public List<AccesorioDTO> accesoriosAceptados(String tipoDecision, List<AccesorioDTO> propuestos) {
        return gestorContratacion.accesoriosAceptados(tipoDecision, propuestos);
    }

    @Override
    public String estadoContratacion(String tipoDecision) {
        return gestorContratacion.estadoContratacion(tipoDecision);
    }

    @Override
    public OrdenEntregaDTO crearOrdenEntrega(SolicitudRentaDTO solicitud, ContratacionRentaDTO contratacion) throws NegocioException {
        return gestorContratacion.crearOrdenEntrega(solicitud, contratacion);
    }

}
