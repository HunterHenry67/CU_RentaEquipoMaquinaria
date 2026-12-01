/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentacion.control;

import Excepciones.NegocioException;
import DTO_infraestructura.CorreoDTO;
import servicioCorreo.ICorreoServicio;
import admContratacionRenta.IAdminContratacionRenta;
import DAO.IAlmacenTemporal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import javax.swing.SwingUtilities;
import DTO_negocio.AccesorioDTO;
import DTO_negocio.ClienteDTO;
import DTO_negocio.ClienteEmpresaDTO;
import DTO_negocio.ContratacionRentaDTO;
import DTO_negocio.CotizacionDTO;
import DTO_negocio.DecisionClienteDTO;
import DTO_negocio.EquipoDTO;
import DTO_negocio.EquipoSolicitadoDTO;
import DTO_negocio.EvaluacionTecnicaDTO;
import DTO_negocio.OrdenEntregaDTO;
import DTO_negocio.PeriodoSolicitadoDTO;
import DTO_negocio.RequerimientoTecnicoDTO;
import DTO_negocio.RequisitoRentaDTO;
import DTO_negocio.ResultadoCancelacionDTO;
import DTO_negocio.SolicitudRentaDTO;
import DTO_negocio.UnidadFisicaDTO;
import DTO_negocio.UsuarioDTO;
import presentacion.mensajes.Mensaje;
import subsistemaInicioSesion.ISubsistemaInicioSesion;

/**
 * @author Home
 */
public class ContratacionRenta implements IContratacionRenta {

    // Las condiciones que el asesor revisa antes de generar la orden (las casillas de la pantalla)
    private static final List<String> CONDICIONES = Arrays.asList("Cliente", "Equipo y Unidad", "Accesorios aceptados", "Periodo", "Tarifa");
    private final IAdminContratacionRenta subsistemaAdminCon;
    private final IAlmacenTemporal almacen;
    private final ISubsistemaInicioSesion subsistemaSesion;
    private final ICorreoServicio correo;
    private ICoordinadorAplicacion coordinador;
    private UsuarioDTO usuario;
    private ClienteDTO clienteActual;
    private SolicitudRentaDTO solicitudActual;
    private CotizacionDTO cotizacionActual;
    private ContratacionRentaDTO contratacionActual;
    private CotizacionDTO cotizacionContratacion;
    private Map<EquipoDTO, String> equiposEvaluados = new LinkedHashMap<>();

    public ContratacionRenta(IAlmacenTemporal almacen, IAdminContratacionRenta subsistemaAdminCon,
            ISubsistemaInicioSesion subsistemaSesion, ICorreoServicio correo) {
        this.almacen = almacen;
        this.subsistemaAdminCon = subsistemaAdminCon;
        this.subsistemaSesion = subsistemaSesion;
        this.correo = Objects.requireNonNull(correo);
    }

    public void setCoordinador(ICoordinadorAplicacion coordinador) {
        this.coordinador = coordinador;
    }

    @Override
    public void abrirIniciarSesion() {
        usuario = null;
        coordinador.mostrarInicioSesion();
    }

    @Override
    public void abrirMenuPrincipal() {
        solicitudActual = null;
        cotizacionActual = null;
        contratacionActual = null;
        cotizacionContratacion = null;
        clienteActual = null;
        equiposEvaluados = new LinkedHashMap<>();
        coordinador.mostrarMenuPrincipal();
    }

    @Override
    public void abrirIdentificacionCliente() {
        coordinador.mostrarIdentificacionCliente(subsistemaAdminCon.buscarCliente(null, null, null, null));
    }

    @Override
    public void abrirBusquedaEquipo() {
        coordinador.mostrarBusquedaEquipo(subsistemaAdminCon.buscarEquipo(""));
    }

    @Override
    public void abrirSolicitudRenta() {
        coordinador.mostrarSolicitudRenta();
    }

    @Override
    public void abrirAnalisisRequerimiento() {
        if (!haySolicitud()) {
            return;
        }
        coordinador.mostrarAnalisisRequerimiento(solicitudActual);
    }

    private void abrirSolicitudDatosFaltantes() {
        if (!haySolicitud()) {
            return;
        }
        coordinador.mostrarSolicitudDatosFaltantes(solicitudActual);
    }

    @Override
    public void abrirEquiposCompatibles() {
        if (!haySolicitud()) {
            return;
        }
        try {
            List<EquipoDTO> compatibles = subsistemaAdminCon.buscarEquipoCompatibles(solicitudActual.getRequerimientos());
            equiposEvaluados = subsistemaAdminCon.buscarEquiposCompatibles(solicitudActual.getRequerimientos());
            long compatiblesEvaluados = equiposEvaluados.values().stream().filter(Objects::isNull).count();
            if (compatibles.size() != compatiblesEvaluados) {
                throw new NegocioException("No se pudo completar la evaluación de compatibilidad.");
            }
            coordinador.mostrarEquiposCompatibles(solicitudActual, equiposEvaluados, equipoPedido());
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
        }
    }

    private void abrirSinEquipoCompatible() {
        if (!haySolicitud()) {
            return;
        }
        coordinador.mostrarSinEquipoCompatible(solicitudActual);
    }

    @Override
    public void abrirSeleccionAccesorios() {
        if (!haySolicitud()) {
            return;
        }
        coordinador.mostrarSeleccionAccesorios(solicitudActual, accesoriosDelRecomendado());
    }

    @Override
    public void abrirEvaluacionTecnica() {
        if (!haySolicitud()) {
            return;
        }
        coordinador.mostrarEvaluacionTecnica(solicitudActual);
    }

    @Override
    public void abrirCambiarPeriodo() {
        if (!haySolicitud()) {
            return;
        }
        coordinador.mostrarCambiarPeriodo(solicitudActual);
    }

    @Override
    public void abrirVerificacionInventario() {
        if (!haySolicitud()) {
            return;
        }
        coordinador.mostrarVerificacionInventario(solicitudActual, unidadesDelRecomendado());
    }

    private void abrirCalendarioUnidad() {
        if (!haySolicitud()) {
            return;
        }
        coordinador.mostrarCalendarioUnidad(solicitudActual);
    }

    @Override
    public void abrirCondicionesContratacion() {
        if (!haySolicitud() || !hayCotizacion()) {
            return;
        }
        coordinador.mostrarCondicionesContratacion(solicitudActual, cotizacionActual);
    }

    @Override
    public void abrirCotizacion() {
        if (!haySolicitud()) {
            return;
        }
        cotizacionActual = null;
        if (!hayCotizacion()) {
            return;
        }
        coordinador.mostrarCotizacion(solicitudActual, cotizacionActual);
    }

    @Override
    public void abrirRequisitosRenta() {
        if (!haySolicitud() || !hayCotizacion()) {
            return;
        }
        coordinador.mostrarRequisitosRenta(solicitudActual);
    }

    @Override
    public void abrirPropuestaRenta() {
        if (!haySolicitud() || !hayCotizacion()) {
            return;
        }
        coordinador.mostrarPropuestaRenta(solicitudActual, cotizacionActual);
    }

    @Override
    public void abrirPropuestaPendiente() {
        if (!haySolicitud() || !hayCotizacion()) {
            return;
        }
        coordinador.mostrarPropuestaPendiente(solicitudActual);
    }

    @Override
    public void abrirMotivoRechazo() {
        coordinador.mostrarMotivoRechazo();
    }

    // La pantalla de solicitud pide pasar a la cancelación; se confirma antes
    @Override
    public void abrirCancelacionSolicitud() {
        if (coordinador.confirmar(Mensaje.CONFIRMAR_CANCELAR_SOLICITUD)) {
            coordinador.mostrarCancelacionSolicitud();
        }
    }

    // La X de las pantallas que dejan la operación: se confirma antes de volver al menú
    @Override
    public void dejarOperacion() {
        if (coordinador.confirmar(Mensaje.CONFIRMAR_DEJAR_OPERACION)) {
            abrirMenuPrincipal();
        }
    }

    // ================================================================ inicio de sesión y clientes
    @Override
    public void pasarDatosUsuario(UsuarioDTO usuario) {
        if (faltanDatos(Mensaje.FALTAN_DATOS_SESION, ValidadorPresentacion.faltantesUsuario(usuario))) {
            return;
        }
        if (!ValidadorPresentacion.correoValido(usuario.getCorreo())) {
            coordinador.mostrarAviso(Mensaje.CORREO_SESION_INVALIDO);
            return;
        }
        if (!ValidadorPresentacion.tieneLongitudMinima(usuario.getContrasenia(), 8)) {
            coordinador.mostrarAviso(Mensaje.CONTRASENIA_CORTA);
            return;
        }
        this.usuario = subsistemaSesion.autenticarUsuario(usuario.getCorreo().trim(), usuario.getContrasenia());
        if (this.usuario == null) {
            coordinador.mostrarAviso(Mensaje.CREDENCIALES_INCORRECTAS);
            return;
        }
        coordinador.mostrarMensaje(Mensaje.SESION_INICIADA);
        abrirMenuPrincipal();
    }

    @Override
    public void buscarClientes(String filtro, String texto) {
        if (ValidadorPresentacion.textoVacio(texto)) {
            coordinador.mostrarClientesEncontrados(subsistemaAdminCon.buscarCliente(null, null, null, null));
            return;
        }
        if ("Teléfono".equals(filtro) && !ValidadorPresentacion.numeroEntero(texto.trim())) {
            coordinador.mostrarAviso(Mensaje.TELEFONO_BUSQUEDA_INVALIDO);
            return;
        }
        String valor = ValidadorPresentacion.textoVacio(texto) ? null : texto.trim();
        String nombre = null;
        String rfc = null;
        String tipo = null;
        String telefono = null;

        if (valor != null) {
            switch (filtro) {
                case "RFC":
                    rfc = valor;
                    break;
                case "Nombre":
                    nombre = valor;
                    break;
                case "Tipo":
                    tipo = valor;
                    break;
                case "Teléfono":
                    telefono = valor;
                    break;
                default:
                    return;
            }

        }
        List<ClienteDTO> encontrados = subsistemaAdminCon.buscarCliente(rfc, nombre, tipo, telefono);
        coordinador.mostrarClientesEncontrados(encontrados);
        if (encontrados.isEmpty()) {
            coordinador.mostrarMensaje(Mensaje.CLIENTE_NO_ENCONTRADO);
        }
    }

    @Override
    public void pasarDatosSolicitudRenta(ClienteDTO cliente) {
        if (!ValidadorPresentacion.seleccionValida(cliente)) {
            coordinador.mostrarAviso(Mensaje.CLIENTE_SIN_SELECCIONAR);
            return;
        }
        this.clienteActual = cliente;
        coordinador.mostrarSolicitudNueva(cliente, "");
    }

    // Registrar cliente nuevo (null) o modificar uno que ya existe
    @Override
    public void pasarDatosRegistroCliente(ClienteDTO cliente) {
        this.clienteActual = cliente;
        coordinador.mostrarRegistroCliente(cliente);
    }

    @Override
    public void registrarCliente(ClienteDTO cliente) {
        if (faltanDatos(Mensaje.FALTAN_DATOS_CLIENTE, ValidadorPresentacion.faltantesCliente(cliente))) {
            return;
        }
        ClienteEmpresaDTO empresa = cliente instanceof ClienteEmpresaDTO e ? e : null;
        if (empresa != null && faltanDatos(Mensaje.FALTAN_DATOS_CLIENTE, ValidadorPresentacion.faltantesEncargado(empresa))) {
            return;
        }
        if (empresa != null && ValidadorPresentacion.textoVacio(empresa.getArchivoIdentificacionEncargado())) {
            coordinador.mostrarAviso(Mensaje.FALTA_IDENTIFICACION_ENCARGADO);
            return;
        }
        if (!ValidadorPresentacion.rfcValido(cliente.getRfc())) {
            coordinador.mostrarAviso(Mensaje.RFC_INVALIDO);
            return;
        }
        if (!ValidadorPresentacion.telefonoValido(cliente.getTelefono())) {
            coordinador.mostrarAviso(Mensaje.TELEFONO_INVALIDO);
            return;
        }
        if (!ValidadorPresentacion.correoValido(cliente.getCorreo())) {
            coordinador.mostrarAviso(Mensaje.CORREO_CLIENTE_INVALIDO);
            return;
        }
        if (empresa != null && !ValidadorPresentacion.telefonoValido(empresa.getTelefonoEncargadoEmpresa())) {
            coordinador.mostrarAviso(Mensaje.TELEFONO_ENCARGADO_INVALIDO);
            return;
        }
        cliente.setRfc(cliente.getRfc().trim().toUpperCase());

        if (cliente.getIdCliente() == null) {
            try {
                subsistemaAdminCon.registrarClienteNuevo(cliente);
                List<ClienteDTO> registrados = subsistemaAdminCon.buscarCliente(cliente.getRfc(), null, null, null);
                if (!registrados.isEmpty()) {
                    cliente = registrados.get(0);
                }
            } catch (NegocioException ex) {
                coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
                return;
            }
        }
        coordinador.mostrarMensaje(empresa != null ? Mensaje.EMPRESA_REGISTRADA : Mensaje.CLIENTE_REGISTRADO);
        this.clienteActual = cliente;
        pasarDatosSolicitudRenta(cliente);
    }

    @Override
    public void buscarEquipos(String texto) {
        List<EquipoDTO> encontrados = subsistemaAdminCon.buscarEquipo(ValidadorPresentacion.textoVacio(texto) ? "" : texto.trim());
        coordinador.mostrarEquiposEncontrados(encontrados);
        if (encontrados.isEmpty()) {
            coordinador.mostrarMensaje(Mensaje.EQUIPO_NO_ENCONTRADO);
        }
    }

    @Override
    public void pasarDatosEquipoSolicitado(EquipoSolicitadoDTO equipo) {
        if (!ValidadorPresentacion.seleccionValida(equipo)) {
            coordinador.mostrarAviso(Mensaje.EQUIPO_SIN_SELECCIONAR);
            return;
        }
        if (this.solicitudActual == null) {
            this.solicitudActual = new SolicitudRentaDTO();
        }
        boolean yaEsta = false;
        EquipoSolicitadoDTO existente = null;
        for (EquipoSolicitadoDTO ya : this.solicitudActual.getEquiposSolicitados()) {
            if (Objects.equals(ya.getDescripcionEquipo(), equipo.getDescripcionEquipo())) {
                existente = ya;
            }
        }
        if (existente == null) {
            this.solicitudActual.getEquiposSolicitados().add(equipo);
        } else {
            int actual = existente.getCantidad() == null ? 1 : existente.getCantidad();
            int nueva = equipo.getCantidad() == null ? 1 : equipo.getCantidad();
            existente.setCantidad(actual + nueva);
        }
        coordinador.mostrarEquiposSolicitados(this.solicitudActual.getEquiposSolicitados());
        coordinador.mostrarSolicitudRenta();
    }

    @Override
    public void registrarSolicitud(SolicitudRentaDTO solicitud) {
        PeriodoSolicitadoDTO periodo = solicitud.getPeriodo();
        if (faltanDatos(Mensaje.FALTAN_DATOS_SOLICITUD, ValidadorPresentacion.faltantesSolicitud(solicitud))) {
            return;
        }
        if (!ValidadorPresentacion.esPeriodoValido(periodo.getFechaInicio(), periodo.getFechaFin())) {
            coordinador.mostrarAviso(Mensaje.FECHAS_SOLICITUD_INVALIDAS);
            return;
        }
        if (solicitud.getEquiposSolicitados() == null || solicitud.getEquiposSolicitados().isEmpty()) {
            coordinador.mostrarAviso(Mensaje.FALTA_EQUIPO_SOLICITUD);
            return;
        }
        ValidadorPresentacion.normalizar(solicitud.getRequerimientos());
        if (solicitud.getCliente() == null) {
            solicitud.setCliente(clienteActual);
        }
        solicitud.setFechaSolicitud(LocalDate.now());
        solicitud.setEstadoSolicitud("Pendiente");
        conservarLoCapturado(solicitud);
        // con el mismo folio se actualiza: un segundo clic no crea otra solicitud
        solicitudActual = solicitud;
        cotizacionActual = null;
        guardarSolicitud();
        coordinador.mostrarMensaje(Mensaje.SOLICITUD_REGISTRADA);
        abrirAnalisisRequerimiento();
    }

    @Override
    public void pasarDatosCancelacion(SolicitudRentaDTO solicitud) {
        try {
            procesarDatosCancelacion(solicitud);
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
        }
    }

    public void procesarDatosCancelacion(SolicitudRentaDTO solicitud) throws NegocioException {
        if (ValidadorPresentacion.textoVacio(solicitud.getMotivoCancelacion())) {
            coordinador.mostrarAviso(Mensaje.FALTA_RAZON_CANCELACION);
            return;
        }
        if (!coordinador.confirmar(Mensaje.CONFIRMAR_REGISTRAR_CANCELACION)) {
            return;
        }
        String folio = solicitudActual == null ? solicitud.getFolio() : solicitudActual.getFolio();
        ResultadoCancelacionDTO resultado;
        if (ValidadorPresentacion.textoVacio(folio)) {
            if (solicitud.getCliente() == null) {
                solicitud.setCliente(clienteActual);
            }
            resultado = subsistemaAdminCon.cancelarBorrador(solicitud);
            folio = solicitud.getFolio();
        } else {
            resultado = subsistemaAdminCon.cancelarSolicitudRenta(folio, solicitud.getMotivoCancelacion());
        }
        if (resultado == null || !resultado.isExitoso()) {
            coordinador.mostrarMensaje(Mensaje.FOLIO_NO_ENCONTRADO, folio);
            return;
        }
        coordinador.mostrarMensaje(Mensaje.CANCELACION_REGISTRADA, folio);
        abrirMenuPrincipal();
    }

    @Override
    public void pasarDatosAnalisisRequerimientos(List<RequerimientoTecnicoDTO> requerimientos) {
        if (!haySolicitud() || !requerimientosValidos(requerimientos, Mensaje.NUMERO_INVALIDO_DATOS_FALTANTES)) {
            return;
        }
        if (ValidadorPresentacion.textoVacio(ValidadorPresentacion.texto(requerimientos, ValidadorPresentacion.ANCHO))
                && ValidadorPresentacion.textoVacio(ValidadorPresentacion.texto(requerimientos, ValidadorPresentacion.TERRENO))) {
            coordinador.mostrarAviso(Mensaje.FALTA_RESPUESTA_CLIENTE);
            return;
        }
        solicitudActual.setRequerimientos(requerimientos);
        solicitudActual.setEstadoSolicitud("En evaluación técnica");
        guardarSolicitud();
        abrirAnalisisRequerimiento();
    }

    @Override
    public void pasarDatosSolicitudDatosFaltantes(List<RequerimientoTecnicoDTO> requerimientos) {
        if (!haySolicitud() || !requerimientosValidos(requerimientos, Mensaje.NUMERO_INVALIDO_ANALISIS)) {
            return;
        }
        solicitudActual.setRequerimientos(requerimientos);
        solicitudActual.setEstadoSolicitud("En espera de información");
        guardarSolicitud();
        abrirSolicitudDatosFaltantes();
    }

    @Override
    public void pasarDatosEquiposCompatibles(List<RequerimientoTecnicoDTO> requerimientos) {
        if (!haySolicitud() || !requerimientosValidos(requerimientos, Mensaje.NUMERO_INVALIDO_ANALISIS)) {
            return;
        }
        if (!hayRequerimientosConNumero(requerimientos)) {
            coordinador.mostrarAviso(Mensaje.FALTA_CARACTERISTICA);
            return;
        }
        solicitudActual.setRequerimientos(requerimientos);
        guardarSolicitud();
        abrirEquiposCompatibles();
    }

    @Override
    public void ningunEquipoCumple() {
        if (!haySolicitud()) {
            return;
        }
        if (equiposEvaluados.containsValue(null) && !coordinador.confirmar(Mensaje.CONFIRMAR_NINGUNO_CUMPLE)) {
            return;
        }
        EvaluacionTecnicaDTO evaluacion = evaluacionParaGuardar();
        evaluacion.setResultado("Sin equipo compatible");
        evaluacion.setRecomendado(null);
        evaluacion.setAlternativo(null);
        evaluacion.setFechaEvaluacion(LocalDate.now());
        evaluacion.setMotivoIncumplimiento(resumenIncumplimientos());
        abrirSinEquipoCompatible();
    }

    @Override
    public void cerrarEvaluacion(EvaluacionTecnicaDTO capturada) {
        if (!haySolicitud()) {
            return;
        }
        if (ValidadorPresentacion.textoVacio(capturada.getMotivoIncumplimiento())) {
            coordinador.mostrarAviso(Mensaje.FALTA_MOTIVO_EVALUACION);
            return;
        }
        evaluacionParaGuardar().setMotivoIncumplimiento(capturada.getMotivoIncumplimiento());
        solicitudActual.setEstadoSolicitud("Sin solución técnica");
        guardarSolicitud();
        abrirMenuPrincipal();
    }

    @Override
    public void pasarDatosSeleccionAccesorios(EvaluacionTecnicaDTO seleccion) {
        if (!haySolicitud()) {
            return;
        }
        if (seleccion == null || !ValidadorPresentacion.seleccionValida(seleccion.getRecomendado())) {
            coordinador.mostrarAviso(Mensaje.SIN_EQUIPO_COMPATIBLE);
            return;
        }
        if (seleccion.getAlternativo() != null
                && Objects.equals(seleccion.getAlternativo().getIdEquipo(), seleccion.getRecomendado().getIdEquipo())) {
            coordinador.mostrarAviso(Mensaje.EQUIPOS_IGUALES);
            return;
        }
        try {
            String folio = solicitudActual.getFolio();
            if (!subsistemaAdminCon.agregarEquipoEvaluacion(folio, seleccion.getRecomendado(), true)) {
                coordinador.mostrarAviso(Mensaje.SIN_EQUIPO_COMPATIBLE);
                return;
            }
            if (!subsistemaAdminCon.agregarEquipoEvaluacion(folio, seleccion.getAlternativo(), false)) {
                coordinador.mostrarAviso(Mensaje.EQUIPOS_IGUALES);
                return;
            }

            List<EquipoDTO> opciones = subsistemaAdminCon.obtenerAccesoriosDisponibles(folio);
            EquipoDTO recomendado = equipoPorId(opciones, seleccion.getRecomendado().getIdEquipo());
            if (recomendado == null) {
                coordinador.mostrarAviso(Mensaje.SIN_EQUIPO_COMPATIBLE);
                return;
            }
            EvaluacionTecnicaDTO evaluacion = evaluacionParaGuardar();
            evaluacion.setResultado("En evaluación");
            evaluacion.setMotivoIncumplimiento(motivoDelPedido());
            evaluacion.setFechaEvaluacion(null);
            evaluacion.setRecomendado(recomendado);
            evaluacion.setAlternativo(seleccion.getAlternativo() == null
                    ? null : equipoPorId(opciones, seleccion.getAlternativo().getIdEquipo()));
            guardarSolicitud();
            coordinador.mostrarSeleccionAccesorios(solicitudActual, recomendado.getAccesorios());
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
        }
    }

    @Override
    public void pasarDatosEvaluacionTecnica(List<AccesorioDTO> opcionalesElegidos) {
        if (!haySolicitud()) {
            return;
        }
        EvaluacionTecnicaDTO evaluacion = evaluacionDe(solicitudActual);
        if (evaluacion == null || !ValidadorPresentacion.seleccionValida(evaluacion.getRecomendado())) {
            coordinador.mostrarAviso(Mensaje.FALTA_RECOMENDADO);
            abrirEquiposCompatibles();
            return;
        }
        try {
            List<AccesorioDTO> propuestos = subsistemaAdminCon.obtenerAccesoriosPropuestos(
                    evaluacion.getRecomendado(), opcionalesElegidos);
            boolean registrado = subsistemaAdminCon.registrarSeleccionAccesorios(solicitudActual.getFolio(), propuestos);
            if (!registrado) {
                coordinador.mostrarAviso(Mensaje.ERROR_REGISTRAR_ACCESORIOS);
                return;
            }
            evaluacion.getRecomendado().setAccesorios(propuestos);
            guardarSolicitud();
            cotizacionActual = null;
            abrirEvaluacionTecnica();
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
            return;
        }
    }

    @Override
    public void pasarDatosVerificacionInventario(SolicitudRentaDTO solicitud) {
        if (solicitud == null || solicitud.getEquiposSolicitados() == null || solicitud.getEquiposSolicitados().isEmpty()) {
            coordinador.mostrarAviso(Mensaje.FALTA_EQUIPO_SOLICITUD);
            return;
        }
        this.solicitudActual = solicitud;
        try {
            EvaluacionTecnicaDTO evaluacion = subsistemaAdminCon.terminarEvaluacion(solicitud.getFolio());
            evaluacion.setMotivoIncumplimiento(motivoDelPedido());
            solicitud.getEquiposSolicitados().get(0).setEvaluacion(evaluacion);
            solicitud.setEstadoSolicitud("En verificación de disponibilidad");
            guardarSolicitud();
            coordinador.mostrarMensaje(Mensaje.EVALUACION_REGISTRADA);
            abrirVerificacionInventario();
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
        }
    }

    @Override
    public void pasarDatosUnidadSeleccionada(UnidadFisicaDTO unidad) {
        if (!ValidadorPresentacion.seleccionValida(unidad)) {
            coordinador.mostrarAviso(Mensaje.UNIDAD_SIN_SELECCIONAR);
            return;
        }
        if (!subsistemaAdminCon.estaDisponible(unidad)) {
            coordinador.mostrarAviso(Mensaje.UNIDAD_NO_DISPONIBLE);
            return;
        }
        if (!haySolicitud()) {
            return;
        }
        solicitudActual.setUnidadSeleccionada(unidad);
        solicitudActual.setEstadoSolicitud("Unidad seleccionada");
        guardarSolicitud();
        // antes de las condiciones se ven los días del periodo de la unidad elegida
        abrirCalendarioUnidad();
    }

    @Override
    public void verMotivoUnidad(UnidadFisicaDTO unidad) {
        if (!ValidadorPresentacion.seleccionValida(unidad)) {
            coordinador.mostrarAviso(Mensaje.UNIDAD_SIN_SELECCIONAR);
            return;
        }
        if (!haySolicitud()) {
            return;
        }
        String estado = unidad.getEstadoUnidad() == null ? "" : unidad.getEstadoUnidad();
        if (estado.startsWith("En mantenimiento")) {
            coordinador.mostrarUnidadMantenimiento(solicitudActual, unidad);
        } else if (estado.startsWith("Ocupada")) {
            coordinador.mostrarUnidadOcupada(solicitudActual, unidad);
        } else {
            coordinador.mostrarMensaje(Mensaje.UNIDAD_DISPONIBLE);
        }
    }

    // Unidad en mantenimiento u ocupada: se toma el equipo alternativo de la evaluación y se buscan sus unidades
    @Override
    public void usarEquipoAlternativo() {
        if (!haySolicitud()) {
            return;
        }
        EvaluacionTecnicaDTO evaluacion = evaluacionDe(solicitudActual);
        if (evaluacion == null || evaluacion.getAlternativo() == null) {
            coordinador.mostrarMensaje(Mensaje.SIN_ALTERNATIVA);
            abrirEquiposCompatibles();
            return;
        }
        EquipoDTO recomendado = evaluacion.getRecomendado();
        EquipoDTO alternativo = evaluacion.getAlternativo();
        // al alternativo se le proponen los mismos accesorios que se eligieron para el recomendado
        alternativo.setAccesorios(subsistemaAdminCon.obtenerAccesoriosPropuestos(alternativo,
                recomendado == null ? null : recomendado.getAccesorios()));
        evaluacion.setRecomendado(alternativo);
        evaluacion.setAlternativo(recomendado);
        solicitudActual.setUnidadSeleccionada(null);
        cotizacionActual = null;
        guardarSolicitud();
        abrirVerificacionInventario();
    }

    @Override
    public void pasarDatosCambioPeriodo(PeriodoSolicitadoDTO periodo) {
        if (periodo == null || !ValidadorPresentacion.fechaValida(periodo.getFechaInicio()) || !ValidadorPresentacion.fechaValida(periodo.getFechaFin())) {
            coordinador.mostrarAviso(Mensaje.FALTAN_FECHAS_PERIODO);
            return;
        }
        if (!ValidadorPresentacion.esPeriodoValido(periodo.getFechaInicio(), periodo.getFechaFin())) {
            coordinador.mostrarAviso(Mensaje.FECHAS_PERIODO_INVALIDAS);
            return;
        }
        if (!haySolicitud()) {
            return;
        }
        periodo.setDiasRenta(periodo.calcularDiasRenta());
        solicitudActual.setPeriodo(periodo);
        solicitudActual.setUnidadSeleccionada(null);
        cotizacionActual = null;
        guardarSolicitud();
        abrirVerificacionInventario();
    }

    @Override
    public void pasarDatosRequisitosRenta(CotizacionDTO cotizacion) {
        this.cotizacionActual = cotizacion;
        abrirRequisitosRenta();
    }

    @Override
    public void pasarDatosPropuestaRenta(List<RequisitoRentaDTO> requisitos) {
        if (!haySolicitud()) {
            return;
        }
        solicitudActual.setRequisitos(requisitos);
        try {
            if (!subsistemaAdminCon.verificarRequisitosRenta(solicitudActual.getFolio(), requisitos)) {
                coordinador.mostrarAviso(Mensaje.REQUISITOS_PENDIENTES);
                coordinador.mostrarRequisitosPendientes();
                return;
            }
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
            return;
        }
        guardarSolicitud();
        coordinador.mostrarMensaje(Mensaje.REQUISITOS_VALIDADOS);
        abrirPropuestaRenta();
    }

    @Override
    public void pasarDatosDecisionCliente(DecisionClienteDTO decision) {
        try {
            procesarDatosDecisionCliente(decision);
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
        }
    }

    public void procesarDatosDecisionCliente(DecisionClienteDTO decision) throws NegocioException {
        if ("RECHAZA".equals(decision.getTipoDecision()) && ValidadorPresentacion.textoVacio(decision.getObservaciones())) {
            coordinador.mostrarAviso(Mensaje.FALTA_MOTIVO_RECHAZO);
            return;
        }
        if (!haySolicitud() || !hayCotizacion()) {
            return;
        }
        decision.setFechaDecision(LocalDate.now());
        cotizacionActual.setDecision(decision);

        // Guarda la decisión a través del subsistema (GestorContratacion -> ContratacionRentaBO)
        if ("RECHAZA".equals(decision.getTipoDecision())) {
            subsistemaAdminCon.rechazarPropuestaRenta(solicitudActual, decision);
        } else {
            subsistemaAdminCon.aceptarPropuestaRenta(solicitudActual, cotizacionActual);
        }

        contratacionActual = armarContratacion(decision);
        cotizacionContratacion = cotizacionDe(contratacionActual);
        String estado = contratacionActual.getEstado();
        if ("RECHAZADA".equals(estado)) {
            solicitudActual.setEstadoSolicitud("Rechazada");
            guardarSolicitud();
            coordinador.mostrarOrdenRechazada(solicitudActual, contratacionActual, cotizacionContratacion, decision.getObservaciones().trim());
        } else if ("PENDIENTE POR ACCESORIO".equals(estado)) {
            solicitudActual.setEstadoSolicitud("Pendiente por accesorio");
            guardarSolicitud();
            contratacionActual = subsistemaAdminCon.registrarContratacion(contratacionActual);
            coordinador.mostrarOrdenEntrega(solicitudActual, contratacionActual, cotizacionContratacion);
        } else if (!unidadSigueLibre()) {
            coordinador.mostrarAviso(Mensaje.UNIDAD_YA_NO_LIBRE);
            abrirVerificacionInventario();
        } else {
            coordinador.mostrarVerificacionCondicion(solicitudActual, contratacionActual, cotizacionContratacion);
        }
    }

    @Override
    public void pasarDatosOrdenEntrega(ContratacionRentaDTO revisada) {
        try {
            procesarDatosOrdenEntrega(revisada);
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
        }
    }

    public void procesarDatosOrdenEntrega(ContratacionRentaDTO revisada) throws NegocioException {
        List<String> revisadas = revisada.getCondicionesAcordadas() == null ? new ArrayList<>()
                : Arrays.asList(revisada.getCondicionesAcordadas().split(", "));
        for (String condicion : CONDICIONES) {
            if (!revisadas.contains(condicion)) {
                coordinador.mostrarAviso(Mensaje.FALTA_CONDICION, condicion);
                return;
            }
        }
        if (!haySolicitud() || !hayCotizacion()) {
            return;
        }
        if (!unidadSigueLibre()) {
            coordinador.mostrarAviso(Mensaje.UNIDAD_YA_NO_LIBRE);
            abrirVerificacionInventario();
            return;
        }
        ContratacionRentaDTO contratacion = contratacionActual;
        contratacion.setCondicionesAcordadas(revisada.getCondicionesAcordadas());
        contratacion.setEstado("FORMALIZADA");
        contratacion.setFechaFormalizacion(LocalDate.now());

        if (!subsistemaAdminCon.generarOrdenEntrega(solicitudActual, contratacion)) {
            throw new NegocioException("No fue posible registrar la orden de entrega.");
        }
        subsistemaAdminCon.ocuparUnidad(solicitudActual.getUnidadSeleccionada(), solicitudActual.getPeriodo());
        solicitudActual.setEstadoSolicitud("Formalizada");
        subsistemaAdminCon.guardarEvaluacionFormalizada(solicitudActual);
        contratacionActual = almacen.buscarContratacionPorFolio(solicitudActual.getFolio());
        cotizacionContratacion = cotizacionDe(contratacionActual);
        coordinador.mostrarOrdenEntrega(solicitudActual, contratacionActual, cotizacionContratacion);
        coordinador.mostrarMensaje(Mensaje.ORDEN_REGISTRADA, solicitudActual.getFolio());
        enviarOrdenPorCorreo(contratacionActual, equipoRecomendado());
    }

    private void enviarOrdenPorCorreo(ContratacionRentaDTO contratacion, EquipoDTO equipo) {
        OrdenEntregaDTO orden = contratacion.getOrdenEntrega();
        ClienteDTO cliente = contratacion.getCliente();
        String folio = orden.getFolioSolicitud();
        if (cliente == null || !ValidadorPresentacion.correoValido(cliente.getCorreo())) {
            coordinador.mostrarAviso(Mensaje.ORDEN_CORREO_NO_ENVIADO, folio);
            return;
        }
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/uuuu");
        String cuerpo = """
                Hola, %s:

                Se registró tu orden de entrega %s.
                Equipo: %s, unidad %s.
                Entrega: %s, %s.
                Dirección: %s.
                """.formatted(cliente.getNombre(), folio, equipo.getModelo(),
                contratacion.getUnidad().getNumeroEconomico(), orden.getFechaEntrega().format(formatoFecha),
                orden.getHorario(), orden.getDireccionEntrega());
        CorreoDTO aviso = new CorreoDTO(cliente.getCorreo().trim(), "Orden de entrega " + folio, cuerpo);
        CompletableFuture.supplyAsync(() -> correo.enviar(aviso)).whenComplete((enviado, error) ->
                SwingUtilities.invokeLater(() -> informarEnvio(folio, Boolean.TRUE.equals(enviado), error)));
    }

    private void informarEnvio(String folio, boolean enviado, Throwable error) {
        if (error != null) {
            System.getLogger(ContratacionRenta.class.getName()).log(System.Logger.Level.WARNING, "Falló el envío de la orden.", error);
        }
        if (enviado) {
            coordinador.mostrarMensaje(Mensaje.ORDEN_CORREO_ENVIADO, folio);
        } else {
            coordinador.mostrarAviso(Mensaje.ORDEN_CORREO_NO_ENVIADO, folio);
        }
    }

    @Override
    public void pasarDatosSolicitudPendiente(ContratacionRentaDTO contratacion) {
        try {
            procesarDatosSolicitudPendiente(contratacion);
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
        }
    }

    public void procesarDatosSolicitudPendiente(ContratacionRentaDTO contratacion) throws NegocioException {
        if (!haySolicitud() || !hayCotizacion()) {
            return;
        }
        contratacion.setEstado("PENDIENTE");
        contratacionActual = subsistemaAdminCon.registrarContratacion(contratacion);
        solicitudActual.setEstadoSolicitud("Pendiente por condiciones");
        guardarSolicitud();
        cotizacionContratacion = cotizacionDe(contratacionActual);
        coordinador.mostrarOrdenEntrega(solicitudActual, contratacionActual, cotizacionContratacion);
    }

    // El asesor regresó a modificar la solicitud: se queda lo que ya había capturado después de registrarla
    private void conservarLoCapturado(SolicitudRentaDTO nueva) {
        if (solicitudActual == null || !Objects.equals(solicitudActual.getFolio(), nueva.getFolio())) {
            return;
        }
        List<RequerimientoTecnicoDTO> requerimientos = ValidadorPresentacion.copia(solicitudActual.getRequerimientos());
        String terreno = ValidadorPresentacion.texto(nueva.getRequerimientos(), ValidadorPresentacion.TERRENO);
        if (!ValidadorPresentacion.textoVacio(terreno)) {
            ValidadorPresentacion.capturar(requerimientos, ValidadorPresentacion.TERRENO, terreno);
        }
        nueva.setRequerimientos(requerimientos);
        nueva.setRequisitos(solicitudActual.getRequisitos());
        nueva.setUnidadSeleccionada(solicitudActual.getUnidadSeleccionada());
        for (EquipoSolicitadoDTO equipo : nueva.getEquiposSolicitados()) {
            for (EquipoSolicitadoDTO anterior : solicitudActual.getEquiposSolicitados()) {
                if (Objects.equals(equipo.getDescripcionEquipo(), anterior.getDescripcionEquipo())) {
                    equipo.setEvaluacion(anterior.getEvaluacion());
                }
            }
        }
    }

    // Consulta desde el menú lo que quedó registrado con ese folio
    @Override
    public void consultarOrdenPorFolio(String folio) {
        if (ValidadorPresentacion.textoVacio(folio)) {
            coordinador.mostrarAviso(Mensaje.FALTA_FOLIO);
            return;
        }
        String buscado = folio.trim().toUpperCase();
        SolicitudRentaDTO solicitud;
        try {
            solicitud = subsistemaAdminCon.validarSolicitudRenta(buscado);
        } catch (NegocioException ex) {
            coordinador.mostrarMensaje(Mensaje.RFC_INVALIDO, buscado);
            return;
        }
        if (solicitud == null) {
            coordinador.mostrarMensaje(Mensaje.FOLIO_NO_ENCONTRADO, buscado);
            return;
        }
        ContratacionRentaDTO contratacion = almacen.buscarContratacionPorFolio(buscado);
        if (contratacion == null || "Cancelada".equalsIgnoreCase(solicitud.getEstadoSolicitud())) {
            coordinador.mostrarMensaje(Mensaje.SOLICITUD_SIN_ORDEN, buscado, solicitud.getEstadoSolicitud());
            return;
        }
        solicitudActual = solicitud;
        contratacionActual = contratacion;
        cotizacionContratacion = cotizacionDe(contratacion);
        coordinador.mostrarOrdenEntrega(solicitudActual, contratacionActual, cotizacionContratacion);
    }

    // ================================================================ DTO que arma el control
    // La contratación con lo que decidió el cliente
    private ContratacionRentaDTO armarContratacion(DecisionClienteDTO decision) {
        ContratacionRentaDTO contratacion = new ContratacionRentaDTO();
        contratacion.setFolioSolicitud(solicitudActual.getFolio());
        contratacion.setCliente(solicitudActual.getCliente());
        contratacion.setFechaInicio(solicitudActual.getPeriodo().getFechaInicio());
        contratacion.setFechaFin(solicitudActual.getPeriodo().getFechaFin());
        contratacion.setUnidad(solicitudActual.getUnidadSeleccionada());
        contratacion.setEstado(subsistemaAdminCon.estadoContratacion(decision.getTipoDecision()));
        EquipoDTO equipo = equipoRecomendado();
        contratacion.setTarifaAcordada(subsistemaAdminCon.tarifaDiaria(equipo));
        contratacion.setAccesorios(subsistemaAdminCon.accesoriosAceptados(decision.getTipoDecision(), equipo.getAccesorios()));
        contratacion.setDepositoGarantia(subsistemaAdminCon.depositoGarantia(solicitudActual.getRequisitos()));
        return contratacion;
    }

    // Los importes de la contratación (solo con los accesorios que aceptó el cliente)
    private CotizacionDTO cotizacionDe(ContratacionRentaDTO contratacion) {
        CotizacionDTO cotizacion = subsistemaAdminCon.generarCotizacion(solicitudActual.getFolio(), equipoRecomendado(),
                solicitudActual.getPeriodo().getDiasRenta(), contratacion.getAccesorios());
        cotizacion.setFolioSolicitud(solicitudActual.getFolio());
        cotizacion.setDepositoGarantia(contratacion.getDepositoGarantia());
        return cotizacion;
    }

    // La cotización con el equipo y los accesorios propuestos; queda registrada con el folio de la solicitud
    // (si se rehace porque el asesor regresó, se actualiza la que ya estaba)
    private boolean hayCotizacion() {
        if (solicitudActual.getRequisitos() == null || solicitudActual.getRequisitos().isEmpty()) {
            solicitudActual.setRequisitos(almacen.obtenerRequisitosRenta());
        }
        if (cotizacionActual != null) {
            return true;
        }
        EquipoDTO equipo = equipoRecomendado();
        if (equipo == null || solicitudActual.getPeriodo() == null || solicitudActual.getPeriodo().getDiasRenta() == null) {
            coordinador.mostrarAviso(Mensaje.FALTA_EQUIPO_Y_PERIODO);
            abrirEquiposCompatibles();
            return false;
        }
        try {
            cotizacionActual = subsistemaAdminCon.generarCotizacion(solicitudActual.getFolio());
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
            return false;
        }
        return true;
    }

    // Las pantallas del flujo necesitan la solicitud que se registró en Solicitud de renta
    private boolean haySolicitud() {
        if (solicitudActual == null) {
            coordinador.mostrarAviso(Mensaje.FALTA_SOLICITUD);
            abrirMenuPrincipal();
            return false;
        }
        if (solicitudActual.getRequerimientos() == null) {
            solicitudActual.setRequerimientos(new ArrayList<>());
        }
        return true;
    }

    // Antes de formalizar se vuelve a preguntar si la unidad elegida sigue libre
    private boolean unidadSigueLibre() {
        UnidadFisicaDTO elegida = solicitudActual.getUnidadSeleccionada();
        EquipoDTO equipo = equipoRecomendado();
        if (elegida == null || equipo == null) {
            return false;
        }
        for (UnidadFisicaDTO unidad : subsistemaAdminCon.verificarDisponibilidadUnidades(equipo, solicitudActual.getPeriodo())) {
            if (Objects.equals(unidad.getIdUnidad(), elegida.getIdUnidad())) {
                return subsistemaAdminCon.estaDisponible(unidad);
            }
        }
        return false;
    }

    // ---------------------------------------------------------------- evaluación técnica
    // El equipo del catálogo que pidió el cliente (el primero de la solicitud)
    private EquipoDTO equipoPedido() {
        List<EquipoSolicitadoDTO> pedidos = solicitudActual.getEquiposSolicitados();
        if (pedidos == null || pedidos.isEmpty() || ValidadorPresentacion.textoVacio(pedidos.get(0).getDescripcionEquipo())) {
            return null;
        }
        List<EquipoDTO> encontrados = subsistemaAdminCon.buscarEquipo(pedidos.get(0).getDescripcionEquipo());
        return encontrados.isEmpty() ? null : encontrados.get(0);
    }

    // La evaluación técnica va con el equipo que pidió el cliente; si todavía no hay, se crea
    private EvaluacionTecnicaDTO evaluacionParaGuardar() {
        if (solicitudActual.getEquiposSolicitados().isEmpty()) {
            EquipoSolicitadoDTO pedido = new EquipoSolicitadoDTO();
            pedido.setCantidad(1);
            solicitudActual.getEquiposSolicitados().add(pedido);
        }
        EquipoSolicitadoDTO pedido = solicitudActual.getEquiposSolicitados().get(0);
        if (pedido.getEvaluacion() == null) {
            pedido.setEvaluacion(new EvaluacionTecnicaDTO());
        }
        return pedido.getEvaluacion();
    }

    // Por qué no se queda el equipo que pidió el cliente (null si sí cumple)
    private String motivoDelPedido() {
        EquipoDTO pedido = equipoPedido();
        String motivo = pedido == null ? null : motivoDe(pedido);
        return motivo == null ? null : pedido.getModelo() + ": " + motivo + ".";
    }

    private String motivoDe(EquipoDTO equipo) {
        for (Map.Entry<EquipoDTO, String> evaluado : equiposEvaluados.entrySet()) {
            if (Objects.equals(evaluado.getKey().getIdEquipo(), equipo.getIdEquipo())) {
                return evaluado.getValue();
            }
        }
        return null;
    }

    private String resumenIncumplimientos() {
        StringBuilder resumen = new StringBuilder();
        for (Map.Entry<EquipoDTO, String> evaluado : equiposEvaluados.entrySet()) {
            if (evaluado.getValue() != null) {
                resumen.append(resumen.length() > 0 ? "\n" : "").append(evaluado.getKey().getModelo()).append(": ").append(evaluado.getValue()).append(".");
            }
        }
        return resumen.toString();
    }

    // ================================================================ apoyo
    // Si falta algún dato pide al coordinador que avise cuáles son
    private boolean faltanDatos(Mensaje aviso, String faltan) {
        if (faltan.isEmpty()) {
            return false;
        }
        coordinador.mostrarAviso(aviso, faltan);
        return true;
    }

    private boolean requerimientosValidos(List<RequerimientoTecnicoDTO> requerimientos, Mensaje avisoNumero) {
        String sinNumero = ValidadorPresentacion.normalizar(requerimientos);
        if (sinNumero != null) {
            coordinador.mostrarAviso(avisoNumero, sinNumero, ValidadorPresentacion.unidad(sinNumero));
            return false;
        }
        return true;
    }

    private boolean hayRequerimientosConNumero(List<RequerimientoTecnicoDTO> requerimientos) {
        return ValidadorPresentacion.valor(requerimientos, ValidadorPresentacion.PROFUNDIDAD) != null
                || ValidadorPresentacion.valor(requerimientos, ValidadorPresentacion.POTENCIA) != null
                || ValidadorPresentacion.valor(requerimientos, ValidadorPresentacion.PESO) != null
                || ValidadorPresentacion.valor(requerimientos, ValidadorPresentacion.ANCHO) != null;
    }

    // La solicitud queda en el almacén temporal: se registra la primera vez y después se actualiza
    private void guardarSolicitud() {
        if (solicitudActual == null) {
            return;
        }
        if (ValidadorPresentacion.textoVacio(solicitudActual.getFolio())) {
            try {
                solicitudActual = subsistemaAdminCon.registrarSolcitud(solicitudActual);
            } catch (NegocioException ex) {
                coordinador.mostrarAviso(Mensaje.FALTAN_DATOS_SOLICITUD);
            }
        }
    }

    private EvaluacionTecnicaDTO evaluacionDe(SolicitudRentaDTO solicitud) {
        List<EquipoSolicitadoDTO> pedidos = solicitud == null ? null : solicitud.getEquiposSolicitados();
        return pedidos == null || pedidos.isEmpty() ? null : pedidos.get(0).getEvaluacion();
    }

    private EquipoDTO equipoRecomendado() {
        EvaluacionTecnicaDTO evaluacion = evaluacionDe(solicitudActual);
        return evaluacion == null ? null : evaluacion.getRecomendado();
    }

    private List<AccesorioDTO> accesoriosDelRecomendado() {
        EquipoDTO recomendado = equipoRecomendado();
        EquipoDTO delCatalogo = recomendado == null ? null : equipoDelCatalogo(recomendado.getIdEquipo());
        return delCatalogo == null ? new ArrayList<>() : delCatalogo.getAccesorios();
    }

    private EquipoDTO equipoDelCatalogo(Long id) {
        for (EquipoDTO e : subsistemaAdminCon.buscarEquipo("")) {
            if (Objects.equals(e.getIdEquipo(), id)) {
                return e;
            }
        }
        return null;
    }

    private EquipoDTO equipoPorId(List<EquipoDTO> equipos, Long id) {
        if (equipos == null || id == null) {
            return null;
        }
        for (EquipoDTO equipo : equipos) {
            if (equipo != null && Objects.equals(equipo.getIdEquipo(), id)) {
                return equipo;
            }
        }
        return null;
    }

    private List<UnidadFisicaDTO> unidadesDelRecomendado() {
        EquipoDTO recomendado = equipoRecomendado();
        if (recomendado == null) {
            return new ArrayList<>();
        }
        return subsistemaAdminCon.verificarDisponibilidadUnidades(recomendado, solicitudActual.getPeriodo());
    }

    @Override
    public void cambiarEstadoRequisitos(String estado) {
        if (!haySolicitud()) {
            return;
        }
        if (!"Pendiente".equals(estado) && !"Cumplida".equals(estado)) {
            return;
        }
        List<RequisitoRentaDTO> requisitos = solicitudActual.getRequisitos();

        if (requisitos == null) {
            return;
        }
        for (RequisitoRentaDTO requisito : requisitos) {
            if ("Identificación oficial".equals(requisito.getDescripcion())) {
                requisito.setEstadoRequisito(estado);
            }
        }
        guardarSolicitud();
    }

}
