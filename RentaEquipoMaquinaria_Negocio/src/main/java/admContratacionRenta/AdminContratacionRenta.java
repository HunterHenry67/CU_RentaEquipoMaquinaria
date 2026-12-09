/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package admContratacionRenta;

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
import objetosNegocio.BO.ClienteBO;
import objetosNegocio.BO.ContratacionRentaBO;
import objetosNegocio.BO.CotizacionBO;
import objetosNegocio.BO.DecisionClienteBO;
import objetosNegocio.BO.EquipoBO;
import objetosNegocio.BO.EvaluacionTecnicaBO;
import objetosNegocio.BO.IEquipoBO;
import objetosNegocio.BO.OrdenEntregaBO;
import objetosNegocio.BO.SolicitudRentaBO;
import objetosNegocio.BO.UnidadFisicaBO;
import servicioCorreo.FServicioCorreo;

/**
 * Fachada del subsistema de contratación de renta. Solo reparte cada petición entre sus gestores, que no se conocen
 * entre sí.
 */
public class AdminContratacionRenta implements IAdminContratacionRenta {

    private final GestorClientes gestorClientes;
    private final GestorSolicitud gestorSolicitud;
    private final GestorEvaluacion gestorEvaluacion;
    private final GestorDisponibilidad disponibilidad;
    private final GestorCotizacion cotizacion;
    private final GestorContratacion contratacion;

    public AdminContratacionRenta() {
        IEquipoBO equipoBO = EquipoBO.getInstance();
        this.gestorClientes = new GestorClientes(new ClienteBO());
        this.gestorSolicitud = new GestorSolicitud(new SolicitudRentaBO());
        this.gestorEvaluacion = new GestorEvaluacion(new EvaluacionTecnicaBO(), equipoBO);
        this.disponibilidad = new GestorDisponibilidad(equipoBO, UnidadFisicaBO.getInstance());
        this.cotizacion = new GestorCotizacion(new CotizacionBO());
        this.contratacion = new GestorContratacion(new ContratacionRentaBO(), new OrdenEntregaBO(), new DecisionClienteBO(),
                new FServicioCorreo());
    }

    @Override
    public List<ClienteDTO> buscarCliente(String rfc, String nombre, String tipo, String telefono) {
        return gestorClientes.buscarPorFiltro(rfc, nombre, tipo, telefono);
    }

    @Override
    public boolean registrarClienteNuevo(ClienteDTO cliente) throws NegocioException {
        return gestorClientes.registrar(cliente) != null;
    }

    @Override
    public List<EquipoDTO> buscarEquipo(String nombreEquipo) {
        return disponibilidad.buscarPorNombre(nombreEquipo);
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
    public List<EquipoDTO> buscarEquipoCompatibles(List<RequerimientoTecnicoDTO> requerimientos) throws NegocioException {
        return gestorEvaluacion.buscarCompatibles(requerimientos);
    }

    @Override
    public boolean agregarEquipoEvaluacion(String folio, EquipoDTO equipo, boolean esRecomendado) throws NegocioException {
        gestorSolicitud.obtenerPorFolio(folio);
        return gestorEvaluacion.agregarEquipo(folio, equipo, esRecomendado);
    }

    @Override
    public List<EquipoDTO> obtenerAccesoriosDisponibles(String folio) throws NegocioException {
        EvaluacionTecnicaDTO evaluacion = gestorEvaluacion.obtenerPorFolio(folio);
        return disponibilidad.listarAccesorios(evaluacion);
    }

    @Override
    public List<UnidadFisicaDTO> verificarDisponibilidadUnidades(EquipoDTO equipo, PeriodoSolicitadoDTO periodo) {
        return disponibilidad.unidadesLibres(equipo, periodo);
    }

    @Override
    public boolean registrarSeleccionAccesorios(String folio, List<AccesorioDTO> accesorios) throws NegocioException {
        return gestorEvaluacion.agregarAccesorios(folio, accesorios);
    }

    @Override
    public EvaluacionTecnicaDTO terminarEvaluacion(String folio) throws NegocioException {
        EvaluacionTecnicaDTO evaluacion = gestorEvaluacion.terminar(folio);
        gestorSolicitud.registrarPropuesta(folio, evaluacion);
        return evaluacion;
    }

    @Override
    public CotizacionDTO generarCotizacion(String folio) throws NegocioException {
        SolicitudRentaDTO solicitud = gestorSolicitud.obtenerPorFolio(folio);
        if (!gestorSolicitud.puedeCotizarse(solicitud)) {
            throw new NegocioException("La solicitud no tiene propuesta o ya no se puede cotizar");
        }
        CotizacionDTO calculada = cotizar(solicitud, solicitud.getAccesoriosPropuestos());
        CotizacionDTO guardada = cotizacion.guardar(folio, calculada);
        gestorSolicitud.actualizarEstado(folio, GestorSolicitud.COTIZADA);
        return guardada;
    }

    @Override
    public boolean verificarRequisitosRenta(String folio, List<RequisitoRentaDTO> requisitos) throws NegocioException {
        SolicitudRentaDTO solicitud = gestorSolicitud.obtenerPorFolio(folio);
        if (!gestorSolicitud.puedeVerificarRequisitos(solicitud)) {
            throw new NegocioException("La solicitud todavía no está cotizada");
        }
        return gestorSolicitud.registrarRequisitos(solicitud, requisitos);
    }

    @Override
    public ResultadoContratacionDTO aceptarPropuestaRenta(String folio, UnidadFisicaDTO unidad, List<AccesorioDTO> accesorios) throws NegocioException {
        if (!gestorSolicitud.validarDatosAceptacion(folio, unidad, accesorios, null, false)) {
            return new ResultadoContratacionDTO(false, "Falta el folio, la unidad o los accesorios", null);
        }
        return aceptar(folio, unidad, accesorios, null);
    }

    @Override
    public OrdenEntregaDTO rechazarPropuestaRenta(String folio, String motivo) throws NegocioException {
        DecisionClienteDTO decision = gestorSolicitud.rechazar(folio, motivo);
        if (!contratacion.registrarDecision(folio, decision)) {
            throw new NegocioException("No se pudo registrar el rechazo");
        }
        return contratacion.generarOrdenRechazo(folio, decision);
    }

    @Override
    public SolicitudRentaDTO registrarSolicitudRenta(SolicitudRentaDTO solicitud) throws NegocioException {
        return gestorSolicitud.registrar(solicitud);
    }

    @Override
    public ResultadoContratacionDTO aceptarParcialPropuestaRenta(String folio, UnidadFisicaDTO unidad, List<AccesorioDTO> accesorios,
            String horario) throws NegocioException {
        if (!gestorSolicitud.validarDatosAceptacion(folio, unidad, accesorios, horario, true)) {
            throw new NegocioException("Falta el folio o el horario de entrega");
        }
        return aceptar(folio, unidad, accesorios, horario);
    }

    // ---------------------------------------------------------------- privados
    // Revisa el estado, la unidad y los accesorios y, si todo está bien, formaliza
    private ResultadoContratacionDTO aceptar(String folio, UnidadFisicaDTO unidad, List<AccesorioDTO> accesorios, String horario)
            throws NegocioException {
        SolicitudRentaDTO solicitud = gestorSolicitud.obtenerPorFolio(folio);
        if (!gestorSolicitud.puedeAceptarse(solicitud)) {
            return new ResultadoContratacionDTO(false, "La solicitud no tiene los requisitos cumplidos", null);
        }
        UnidadFisicaDTO disponible = disponibilidad.buscarUnidadDisponible(
                solicitud.getEquipoPropuesto(), solicitud.getPeriodo(), unidad.getIdUnidad());
        if (disponible == null) {
            return new ResultadoContratacionDTO(false, "La unidad no está entre las disponibles para el equipo y el periodo de la propuesta", null);
        }
        String errorAccesorios = gestorSolicitud.errorAccesoriosAceptados(accesorios, solicitud.getAccesoriosPropuestos());
        if (errorAccesorios != null) {
            return new ResultadoContratacionDTO(false, errorAccesorios, null);
        }
        DecisionClienteDTO decision = gestorSolicitud.registrarAceptacion(solicitud, disponible, accesorios);
        CotizacionDTO aceptada = cotizacion.guardar(folio, cotizar(solicitud, accesorios));
        aceptada.setDecision(decision);
        return formalizar(folio, solicitud, decision, horario, aceptada);
    }

    private CotizacionDTO cotizar(SolicitudRentaDTO solicitud, List<AccesorioDTO> accesorios) throws NegocioException {
        CondicionesRentaDTO condiciones = cotizacion.determinarCondiciones(solicitud.getEquipoPropuesto(), solicitud.getPeriodo(), accesorios);
        List<DetalleCotizacionDTO> detalles = cotizacion.calcularDetalle(condiciones);
        return cotizacion.calcularTotal(detalles);
    }

    // Contratación, decisión, unidad apartada, solicitud, evaluación, cotización y orden. Si algo falla se deshace lo hecho
    private ResultadoContratacionDTO formalizar(String folio, SolicitudRentaDTO solicitud, DecisionClienteDTO decision,
            String horario, CotizacionDTO aceptada) {
        ContratacionRentaDTO registrada = null;
        boolean apartada = false;
        boolean solicitudGuardada = false;
        boolean evaluacionGuardada = false;
        boolean cotizacionGuardada = false;
        OrdenEntregaDTO orden = null;
        try {
            registrada = contratacion.crearContratacion(solicitud);
            if (registrada != null && contratacion.registrarDecision(folio, decision)) {
                apartada = disponibilidad.apartarUnidad(solicitud.getUnidad(), solicitud.getPeriodo());
            }
            if (apartada) {
                solicitudGuardada = gestorSolicitud.formalizar(folio);
            }
            if (solicitudGuardada) {
                evaluacionGuardada = gestorEvaluacion.formalizar(folio);
            }
            if (evaluacionGuardada) {
                cotizacionGuardada = cotizacion.formalizar(folio);
            }
            if (cotizacionGuardada) {
                orden = contratacion.generarOrden(registrada, horario, solicitud.getDireccionObra());
            }
        } catch (RuntimeException ex) {
            orden = null;
        }
        if (orden == null) {
            if (cotizacionGuardada) {
                cotizacion.descartarFormalizacion(folio);
            }
            if (evaluacionGuardada) {
                gestorEvaluacion.descartarFormalizacion(folio);
            }
            if (solicitudGuardada) {
                gestorSolicitud.descartarFormalizacion(folio);
            }
            if (apartada) {
                disponibilidad.liberarUnidad(solicitud.getUnidad(), solicitud.getPeriodo());
            }
            if (registrada != null) {
                contratacion.cancelarContratacion(registrada);
            }
            return new ResultadoContratacionDTO(false, "No se pudo formalizar; se deshicieron los cambios", null);
        }
        boolean enviado = contratacion.enviarOrdenPorCorreo(folio, registrada, solicitud.getEquipoPropuesto());
        String mensaje = "Propuesta aceptada y orden generada"
                + (enviado ? "; se mandó al servicio de correo" : "; no se pudo enviar el correo al cliente");
        return new ResultadoContratacionDTO(true, mensaje, aceptada);
    }
}
