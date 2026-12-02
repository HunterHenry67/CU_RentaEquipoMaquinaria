/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentacion.control;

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
import DTO_negocio.ResultadoContratacionDTO;
import DTO_negocio.SolicitudRentaDTO;
import DTO_negocio.UnidadFisicaDTO;
import DTO_negocio.UsuarioDTO;
import Excepciones.NegocioException;
import admContratacionRenta.IAdminContratacionRenta;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import presentacion.mensajes.Mensaje;
import subsistemaInicioSesion.ISubsistemaInicioSesion;

/**
 * Control de aplicación: valida lo que captura el asesor, arma los DTO y le pide al subsistema cada operación.
 * Al coordinador le pide qué pantalla mostrar.
 */
public class ContratacionRenta implements IContratacionRenta {

    // Las condiciones que el asesor revisa antes de generar la orden (las casillas de la pantalla)
    private static final List<String> CONDICIONES = Arrays.asList("Cliente", "Equipo y Unidad", "Accesorios aceptados", "Periodo", "Tarifa");
    // Los requisitos que la pantalla le muestra al asesor para que los marque
    private static final String IDENTIFICACION = "Identificación oficial";
    private static final String DEPOSITO = "Depósito de garantía";
    // El horario de entrega que se le confirma al cliente en Verificación de condiciones
    private static final String HORARIO_ENTREGA = "antes de las 8:00 AM";

    private final IAdminContratacionRenta subsistemaAdminCon;
    private final ISubsistemaInicioSesion subsistemaSesion;
    private ICoordinadorAplicacion coordinador;
    private UsuarioDTO usuario;
    private ClienteDTO clienteActual;
    private SolicitudRentaDTO solicitudActual;
    private EvaluacionTecnicaDTO evaluacionActual;
    private CotizacionDTO cotizacionActual;
    private ContratacionRentaDTO contratacionActual;
    private CotizacionDTO cotizacionContratacion;
    private DecisionClienteDTO decisionActual;
    private Map<EquipoDTO, String> equiposEvaluados = new LinkedHashMap<>();
    // Lo que se mostró en esta sesión, para consultarlo desde el menú por folio
    private final Map<String, Object[]> consultados = new HashMap<>();

    public ContratacionRenta(IAdminContratacionRenta subsistemaAdminCon, ISubsistemaInicioSesion subsistemaSesion) {
        this.subsistemaAdminCon = subsistemaAdminCon;
        this.subsistemaSesion = subsistemaSesion;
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
        evaluacionActual = null;
        cotizacionActual = null;
        contratacionActual = null;
        cotizacionContratacion = null;
        decisionActual = null;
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

    // Los equipos que cumplen y, si no cumple, el que pidió el cliente
    @Override
    public void abrirEquiposCompatibles() {
        if (!haySolicitud()) {
            return;
        }
        try {
            List<EquipoDTO> compatibles = subsistemaAdminCon.buscarEquipoCompatibles(solicitudActual.getRequerimientos());
            equiposEvaluados = new LinkedHashMap<>();
            for (EquipoDTO equipo : compatibles) {
                equiposEvaluados.put(equipo, null);
            }
            EquipoDTO pedido = equipoPedido();
            if (pedido != null && equipoPorId(compatibles, pedido.getIdEquipo()) == null) {
                equiposEvaluados.put(pedido, "no cumple con los requerimientos técnicos");
            }
            coordinador.mostrarEquiposCompatibles(solicitudActual, evaluacionActual, equiposEvaluados, pedido);
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
        }
    }

    private void abrirSinEquipoCompatible() {
        if (!haySolicitud()) {
            return;
        }
        coordinador.mostrarSinEquipoCompatible(solicitudActual, evaluacionActual);
    }

    @Override
    public void abrirSeleccionAccesorios() {
        if (!haySolicitud()) {
            return;
        }
        EquipoDTO recomendado = evaluacionActual == null ? null : evaluacionActual.getRecomendado();
        coordinador.mostrarSeleccionAccesorios(solicitudActual, recomendado == null ? new ArrayList<>() : recomendado.getAccesorios());
    }

    @Override
    public void abrirEvaluacionTecnica() {
        if (!haySolicitud()) {
            return;
        }
        coordinador.mostrarEvaluacionTecnica(solicitudActual, evaluacionActual);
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
        EquipoDTO equipo = solicitudActual.getEquipoPropuesto();
        coordinador.mostrarVerificacionInventario(solicitudActual, equipo == null ? new ArrayList<>()
                : subsistemaAdminCon.verificarDisponibilidadUnidades(equipo, solicitudActual.getPeriodo()));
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
        String valor = texto.trim();
        String rfc = "RFC".equals(filtro) ? valor : null;
        String nombre = "Nombre".equals(filtro) ? valor : null;
        String tipo = "Tipo".equals(filtro) ? valor : null;
        String telefono = "Teléfono".equals(filtro) ? valor : null;
        if (rfc == null && nombre == null && tipo == null && telefono == null) {
            return;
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
        this.solicitudActual = null;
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

    // ================================================================ solicitud
    // Antes de registrarla, el equipo se agrega a la captura; ya registrada, se le pide al subsistema
    @Override
    public void pasarDatosEquipoSolicitado(EquipoSolicitadoDTO equipo) {
        if (!ValidadorPresentacion.seleccionValida(equipo)) {
            coordinador.mostrarAviso(Mensaje.EQUIPO_SIN_SELECCIONAR);
            return;
        }
        if (solicitudActual == null) {
            solicitudActual = new SolicitudRentaDTO();
        }
        if (!ValidadorPresentacion.textoVacio(solicitudActual.getFolio())) {
            try {
                subsistemaAdminCon.agregarEquipoSolicitud(solicitudActual.getFolio(), equipo);
            } catch (NegocioException ex) {
                coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
                return;
            }
        }
        EquipoSolicitadoDTO existente = null;
        for (EquipoSolicitadoDTO ya : solicitudActual.getEquiposSolicitados()) {
            if (Objects.equals(ya.getDescripcionEquipo(), equipo.getDescripcionEquipo())) {
                existente = ya;
            }
        }
        if (existente == null) {
            solicitudActual.getEquiposSolicitados().add(equipo);
        } else {
            int actual = existente.getCantidad() == null ? 1 : existente.getCantidad();
            int nueva = equipo.getCantidad() == null ? 1 : equipo.getCantidad();
            existente.setCantidad(actual + nueva);
        }
        coordinador.mostrarEquiposSolicitados(solicitudActual.getEquiposSolicitados());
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
        conservarLoCapturado(solicitud);
        // con el mismo folio el subsistema actualiza la misma solicitud: un segundo clic no crea otra
        try {
            solicitudActual = subsistemaAdminCon.registrarSolicitudRenta(solicitud);
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
            return;
        }
        cotizacionActual = null;
        coordinador.mostrarMensaje(Mensaje.SOLICITUD_REGISTRADA);
        abrirAnalisisRequerimiento();
    }

    // Sin folio todavía no hay nada registrado: solo se deja la captura
    @Override
    public void pasarDatosCancelacion(String motivo) {
        if (ValidadorPresentacion.textoVacio(motivo)) {
            coordinador.mostrarAviso(Mensaje.FALTA_RAZON_CANCELACION);
            return;
        }
        if (!coordinador.confirmar(Mensaje.CONFIRMAR_REGISTRAR_CANCELACION)) {
            return;
        }
        String folio = solicitudActual == null ? null : solicitudActual.getFolio();
        if (ValidadorPresentacion.textoVacio(folio)) {
            abrirMenuPrincipal();
            return;
        }
        try {
            ResultadoCancelacionDTO resultado = subsistemaAdminCon.cancelarSolicitudRenta(folio, motivo.trim());
            if (resultado == null || !Boolean.TRUE.equals(resultado.getExito())) {
                coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, resultado == null ? "" : resultado.getMensaje());
                return;
            }
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
            return;
        }
        coordinador.mostrarMensaje(Mensaje.CANCELACION_REGISTRADA, folio);
        abrirMenuPrincipal();
    }

    // ================================================================ evaluación técnica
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
        abrirAnalisisRequerimiento();
    }

    @Override
    public void pasarDatosSolicitudDatosFaltantes(List<RequerimientoTecnicoDTO> requerimientos) {
        if (!haySolicitud() || !requerimientosValidos(requerimientos, Mensaje.NUMERO_INVALIDO_ANALISIS)) {
            return;
        }
        solicitudActual.setRequerimientos(requerimientos);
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
        evaluacionActual = new EvaluacionTecnicaDTO();
        evaluacionActual.setFolioSolicitud(solicitudActual.getFolio());
        evaluacionActual.setResultado("Sin equipo compatible");
        evaluacionActual.setFechaEvaluacion(LocalDate.now());
        evaluacionActual.setMotivoIncumplimiento(resumenIncumplimientos());
        abrirSinEquipoCompatible();
    }

    @Override
    public void cerrarEvaluacion(EvaluacionTecnicaDTO capturada) {
        if (!haySolicitud()) {
            return;
        }
        if (capturada == null || ValidadorPresentacion.textoVacio(capturada.getMotivoIncumplimiento())) {
            coordinador.mostrarAviso(Mensaje.FALTA_MOTIVO_EVALUACION);
            return;
        }
        abrirMenuPrincipal();
    }

    // El recomendado y la alternativa pasan a la evaluación; después se piden sus accesorios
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
            evaluacionActual = new EvaluacionTecnicaDTO();
            evaluacionActual.setFolioSolicitud(folio);
            evaluacionActual.setResultado("En evaluación");
            evaluacionActual.setMotivoIncumplimiento(motivoDelPedido());
            evaluacionActual.setRecomendado(recomendado);
            evaluacionActual.setAlternativo(seleccion.getAlternativo() == null ? null
                    : equipoPorId(opciones, seleccion.getAlternativo().getIdEquipo()));
            solicitudActual.setEquipoPropuesto(recomendado);
            cotizacionActual = null;
            coordinador.mostrarSeleccionAccesorios(solicitudActual, recomendado.getAccesorios());
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
        }
    }

    // La pantalla manda los opcionales que eligió el asesor; los indispensables del equipo siempre van
    @Override
    public void pasarDatosEvaluacionTecnica(List<AccesorioDTO> opcionalesElegidos) {
        if (!haySolicitud()) {
            return;
        }
        if (evaluacionActual == null || !ValidadorPresentacion.seleccionValida(evaluacionActual.getRecomendado())) {
            coordinador.mostrarAviso(Mensaje.FALTA_RECOMENDADO);
            abrirEquiposCompatibles();
            return;
        }
        List<AccesorioDTO> elegidos = new ArrayList<>();
        for (AccesorioDTO accesorio : evaluacionActual.getRecomendado().getAccesorios()) {
            if (Boolean.TRUE.equals(accesorio.getEsObligatorio()) || equipoTieneAccesorio(opcionalesElegidos, accesorio)) {
                elegidos.add(accesorio);
            }
        }
        try {
            if (!subsistemaAdminCon.registrarSeleccionAccesorios(solicitudActual.getFolio(), elegidos)) {
                coordinador.mostrarAviso(Mensaje.ERROR_REGISTRAR_ACCESORIOS);
                return;
            }
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
            return;
        }
        evaluacionActual.setAccesorios(elegidos);
        solicitudActual.setAccesoriosPropuestos(elegidos);
        cotizacionActual = null;
        abrirEvaluacionTecnica();
    }

    // Se termina la evaluación: la solicitud queda con su propuesta (equipo y accesorios)
    @Override
    public void pasarDatosVerificacionInventario(SolicitudRentaDTO solicitud) {
        if (!haySolicitud()) {
            return;
        }
        try {
            EvaluacionTecnicaDTO terminada = subsistemaAdminCon.terminarEvaluacion(solicitudActual.getFolio());
            terminada.setMotivoIncumplimiento(motivoDelPedido());
            evaluacionActual = terminada;
            solicitudActual.setEquipoPropuesto(conAccesorios(terminada.getRecomendado(), terminada.getAccesorios()));
            solicitudActual.setAccesoriosPropuestos(terminada.getAccesorios());
            solicitudActual.setUnidad(null);
            cotizacionActual = null;
            coordinador.mostrarMensaje(Mensaje.EVALUACION_REGISTRADA);
            abrirVerificacionInventario();
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
        }
    }

    // ================================================================ disponibilidad
    @Override
    public void pasarDatosUnidadSeleccionada(UnidadFisicaDTO unidad) {
        if (!ValidadorPresentacion.seleccionValida(unidad)) {
            coordinador.mostrarAviso(Mensaje.UNIDAD_SIN_SELECCIONAR);
            return;
        }
        if (!haySolicitud()) {
            return;
        }
        if (!unidadSigueLibre(unidad)) {
            coordinador.mostrarAviso(Mensaje.UNIDAD_NO_DISPONIBLE);
            abrirVerificacionInventario();
            return;
        }
        solicitudActual.setUnidad(unidad);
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

    // Sin unidad para el recomendado se toma la alternativa: se vuelve a evaluar con ella como recomendado
    @Override
    public void usarEquipoAlternativo() {
        if (!haySolicitud()) {
            return;
        }
        if (evaluacionActual == null || evaluacionActual.getAlternativo() == null) {
            coordinador.mostrarMensaje(Mensaje.SIN_ALTERNATIVA);
            abrirEquiposCompatibles();
            return;
        }
        EquipoDTO alternativo = evaluacionActual.getAlternativo();
        EquipoDTO recomendado = evaluacionActual.getRecomendado();
        String folio = solicitudActual.getFolio();
        try {
            if (!subsistemaAdminCon.agregarEquipoEvaluacion(folio, alternativo, true)
                    || !subsistemaAdminCon.agregarEquipoEvaluacion(folio, recomendado, false)) {
                coordinador.mostrarAviso(Mensaje.SIN_EQUIPO_COMPATIBLE);
                return;
            }
            // a la alternativa se le proponen los mismos accesorios que se eligieron (y siempre sus indispensables)
            EquipoDTO conSusAccesorios = equipoPorId(subsistemaAdminCon.obtenerAccesoriosDisponibles(folio), alternativo.getIdEquipo());
            List<AccesorioDTO> elegidos = new ArrayList<>();
            for (AccesorioDTO accesorio : conSusAccesorios == null ? new ArrayList<AccesorioDTO>() : conSusAccesorios.getAccesorios()) {
                if (Boolean.TRUE.equals(accesorio.getEsObligatorio()) || equipoTieneAccesorio(evaluacionActual.getAccesorios(), accesorio)) {
                    elegidos.add(accesorio);
                }
            }
            if (!subsistemaAdminCon.registrarSeleccionAccesorios(folio, elegidos)) {
                coordinador.mostrarAviso(Mensaje.ERROR_REGISTRAR_ACCESORIOS);
                return;
            }
            EvaluacionTecnicaDTO terminada = subsistemaAdminCon.terminarEvaluacion(folio);
            terminada.setMotivoIncumplimiento(evaluacionActual.getMotivoIncumplimiento());
            evaluacionActual = terminada;
            solicitudActual.setEquipoPropuesto(conAccesorios(terminada.getRecomendado(), terminada.getAccesorios()));
            solicitudActual.setAccesoriosPropuestos(terminada.getAccesorios());
            solicitudActual.setUnidad(null);
            cotizacionActual = null;
            abrirVerificacionInventario();
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
        }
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
        EquipoDTO propuesto = solicitudActual.getEquipoPropuesto();
        List<AccesorioDTO> propuestos = solicitudActual.getAccesoriosPropuestos();
        solicitudActual.setPeriodo(periodo);
        try {
            solicitudActual = subsistemaAdminCon.registrarSolicitudRenta(solicitudActual);
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
            return;
        }
        solicitudActual.setEquipoPropuesto(propuesto);
        solicitudActual.setAccesoriosPropuestos(propuestos);
        solicitudActual.setUnidad(null);
        cotizacionActual = null;
        abrirVerificacionInventario();
    }

    // ================================================================ cotización y requisitos
    @Override
    public void pasarDatosRequisitosRenta(CotizacionDTO cotizacion) {
        abrirRequisitosRenta();
    }

    @Override
    public void pasarDatosPropuestaRenta(List<RequisitoRentaDTO> requisitos) {
        if (!haySolicitud()) {
            return;
        }
        boolean cumple;
        try {
            cumple = subsistemaAdminCon.verificarRequisitosRenta(solicitudActual.getFolio(), requisitos);
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
            return;
        }
        // lo que marcó el asesor se queda solo si el subsistema aceptó la lista
        solicitudActual.setRequisitos(requisitos);
        if (!cumple) {
            coordinador.mostrarAviso(Mensaje.REQUISITOS_PENDIENTES);
            coordinador.mostrarRequisitosPendientes();
            return;
        }
        coordinador.mostrarMensaje(Mensaje.REQUISITOS_VALIDADOS);
        abrirPropuestaRenta();
    }

    @Override
    public void cambiarEstadoRequisitos(String estado) {
        if (!haySolicitud()) {
            return;
        }
        if (!"Pendiente".equals(estado) && !"Cumplida".equals(estado)) {
            return;
        }
        for (RequisitoRentaDTO requisito : solicitudActual.getRequisitos()) {
            if (IDENTIFICACION.equals(requisito.getDescripcion())) {
                requisito.setEstadoRequisito(estado);
            }
        }
    }

    // ================================================================ decisión del cliente y orden
    @Override
    public void pasarDatosDecisionCliente(DecisionClienteDTO decision) {
        if (decision == null || ValidadorPresentacion.textoVacio(decision.getTipoDecision())) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, "Selecciona la decisión del cliente para continuar.");
            return;
        }
        String tipo = decision.getTipoDecision();
        if ("RECHAZA".equals(tipo) && ValidadorPresentacion.textoVacio(decision.getObservaciones())) {
            coordinador.mostrarAviso(Mensaje.FALTA_MOTIVO_RECHAZO);
            return;
        }
        if (!haySolicitud() || !hayCotizacion()) {
            return;
        }
        decisionActual = decision;
        try {
            if ("RECHAZA".equals(tipo)) {
                OrdenEntregaDTO hojaRechazo = subsistemaAdminCon.rechazarPropuestaRenta(solicitudActual.getFolio(), decision.getObservaciones().trim());
                if (hojaRechazo == null) {
                    coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, "No se pudo registrar el rechazo de la propuesta.");
                    return;
                }
                contratacionActual = contratacionParaMostrar("RECHAZADA", solicitudActual.getAccesoriosPropuestos());
                contratacionActual.getOrdenEntrega().setIdOrdenEntrega(hojaRechazo.getIdOrdenEntrega());
                contratacionActual.getOrdenEntrega().setFechaGeneracion(hojaRechazo.getFechaGeneracion());
                cotizacionContratacion = cotizacionActual;
                recordar();
                coordinador.mostrarOrdenRechazada(solicitudActual, contratacionActual, cotizacionContratacion, decision.getObservaciones().trim());
            } else if ("NO ACEPTA INDISPENSABLE".equals(tipo)) {
                // sin el indispensable el subsistema no genera la orden: la solicitud queda pendiente
                ResultadoContratacionDTO resultado = subsistemaAdminCon.aceptarParcialPropuestaRenta(solicitudActual.getFolio(),
                        solicitudActual.getUnidad(), accesorios(false), HORARIO_ENTREGA);
                if (Boolean.TRUE.equals(resultado.getExito())) {
                    mostrarOrdenFormalizada(resultado, accesorios(false));
                    return;
                }
                contratacionActual = contratacionParaMostrar("PENDIENTE POR ACCESORIO", new ArrayList<>());
                contratacionActual.setCondicionesAcordadas(resultado.getMensaje());
                cotizacionContratacion = cotizacionActual;
                coordinador.mostrarOrdenEntrega(solicitudActual, contratacionActual, cotizacionContratacion);
            } else {
                // ACEPTA y ACEPTA PARCIAL: antes de la orden el asesor revisa las condiciones
                boolean parcial = "ACEPTA PARCIAL".equals(tipo);
                List<AccesorioDTO> aceptados = parcial ? accesorios(true) : solicitudActual.getAccesoriosPropuestos();
                contratacionActual = contratacionParaMostrar(parcial ? "ACEPTA PARCIAL" : "ACEPTA", aceptados);
                cotizacionContratacion = parcial ? null : cotizacionActual;
                coordinador.mostrarVerificacionCondicion(solicitudActual, contratacionActual, cotizacionContratacion);
            }
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
        }
    }

    @Override
    public void pasarDatosOrdenEntrega(ContratacionRentaDTO revisada) {
        List<String> revisadas = revisada == null || revisada.getCondicionesAcordadas() == null ? new ArrayList<>()
                : Arrays.asList(revisada.getCondicionesAcordadas().split(", "));
        for (String condicion : CONDICIONES) {
            if (!revisadas.contains(condicion)) {
                coordinador.mostrarAviso(Mensaje.FALTA_CONDICION, condicion);
                return;
            }
        }
        if (!haySolicitud() || !hayCotizacion() || contratacionActual == null || decisionActual == null) {
            return;
        }
        List<AccesorioDTO> aceptados = contratacionActual.getAccesorios();
        try {
            ResultadoContratacionDTO resultado = "ACEPTA PARCIAL".equals(decisionActual.getTipoDecision())
                    ? subsistemaAdminCon.aceptarParcialPropuestaRenta(solicitudActual.getFolio(), solicitudActual.getUnidad(), aceptados, HORARIO_ENTREGA)
                    : subsistemaAdminCon.aceptarPropuestaRenta(solicitudActual.getFolio(), solicitudActual.getUnidad(), aceptados);
            if (!Boolean.TRUE.equals(resultado.getExito())) {
                coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, resultado.getMensaje());
                if (resultado.getMensaje() != null && resultado.getMensaje().contains("unidad")) {
                    abrirVerificacionInventario();
                }
                return;
            }
            contratacionActual.setCondicionesAcordadas(revisada.getCondicionesAcordadas());
            mostrarOrdenFormalizada(resultado, aceptados);
        } catch (NegocioException ex) {
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
        }
    }

    // "No generar": la orden no se registra y la solicitud se queda como estaba
    @Override
    public void pasarDatosSolicitudPendiente(ContratacionRentaDTO contratacion) {
        if (!haySolicitud() || contratacionActual == null) {
            return;
        }
        contratacionActual.setEstado("PENDIENTE");
        coordinador.mostrarOrdenEntrega(solicitudActual, contratacionActual, cotizacionContratacion == null ? cotizacionActual : cotizacionContratacion);
    }

    // Consulta desde el menú lo que se mostró en esta sesión con ese folio
    @Override
    public void consultarOrdenPorFolio(String folio) {
        if (ValidadorPresentacion.textoVacio(folio)) {
            coordinador.mostrarAviso(Mensaje.FALTA_FOLIO);
            return;
        }
        String buscado = folio.trim().toUpperCase();
        Object[] guardado = consultados.get(buscado);
        if (guardado == null) {
            coordinador.mostrarMensaje(Mensaje.FOLIO_NO_ENCONTRADO, buscado);
            return;
        }
        solicitudActual = (SolicitudRentaDTO) guardado[0];
        contratacionActual = (ContratacionRentaDTO) guardado[1];
        cotizacionContratacion = (CotizacionDTO) guardado[2];
        coordinador.mostrarOrdenEntrega(solicitudActual, contratacionActual, cotizacionContratacion);
    }

    // ================================================================ DTO que arma el control para las pantallas
    private void mostrarOrdenFormalizada(ResultadoContratacionDTO resultado, List<AccesorioDTO> aceptados) {
        cotizacionContratacion = resultado.getCotizacion();
        contratacionActual = contratacionParaMostrar("FORMALIZADA", aceptados);
        contratacionActual.setFechaFormalizacion(LocalDate.now());
        recordar();
        coordinador.mostrarOrdenEntrega(solicitudActual, contratacionActual, cotizacionContratacion);
        coordinador.mostrarMensaje(Mensaje.ORDEN_REGISTRADA, solicitudActual.getFolio());
        boolean enviado = resultado.getMensaje() != null && resultado.getMensaje().contains("se mandó al servicio de correo");
        if (enviado) {
            coordinador.mostrarMensaje(Mensaje.ORDEN_CORREO_ENVIADO, solicitudActual.getFolio());
        } else {
            coordinador.mostrarAviso(Mensaje.ORDEN_CORREO_NO_ENVIADO, solicitudActual.getFolio());
        }
    }

    // Lo que muestran Verificación de condiciones y la orden: la solicitud, la unidad y lo que aceptó el cliente
    private ContratacionRentaDTO contratacionParaMostrar(String estado, List<AccesorioDTO> aceptados) {
        ContratacionRentaDTO contratacion = new ContratacionRentaDTO();
        contratacion.setCliente(solicitudActual.getCliente());
        contratacion.setFechaInicio(solicitudActual.getPeriodo().getFechaInicio());
        contratacion.setFechaFin(solicitudActual.getPeriodo().getFechaFin());
        contratacion.setUnidad(solicitudActual.getUnidad());
        contratacion.setEstado(estado);
        EquipoDTO equipo = solicitudActual.getEquipoPropuesto();
        contratacion.setTarifaAcordada(equipo == null ? null : equipo.getCostoDiario());
        contratacion.setDepositoGarantia(cotizacionActual == null ? null : cotizacionActual.getDepositoGarantia());
        contratacion.setAccesorios(aceptados == null ? new ArrayList<>() : new ArrayList<>(aceptados));
        OrdenEntregaDTO orden = new OrdenEntregaDTO();
        orden.setFechaEntrega(solicitudActual.getPeriodo().getFechaInicio());
        orden.setDireccionEntrega(solicitudActual.getDireccionObra());
        orden.setHorario(HORARIO_ENTREGA);
        orden.setEstadoOrden(estado);
        contratacion.setOrdenEntrega(orden);
        return contratacion;
    }

    // Los accesorios propuestos que se quedan: solo los indispensables (true) o solo los opcionales (false)
    private List<AccesorioDTO> accesorios(boolean indispensables) {
        List<AccesorioDTO> lista = new ArrayList<>();
        for (AccesorioDTO accesorio : solicitudActual.getAccesoriosPropuestos()) {
            if (Boolean.TRUE.equals(accesorio.getEsObligatorio()) == indispensables) {
                lista.add(accesorio);
            }
        }
        return lista;
    }

    private boolean unidadSigueLibre(UnidadFisicaDTO unidad) {
        EquipoDTO equipo = solicitudActual.getEquipoPropuesto();
        if (equipo == null) {
            return false;
        }
        for (UnidadFisicaDTO libre : subsistemaAdminCon.verificarDisponibilidadUnidades(equipo, solicitudActual.getPeriodo())) {
            if (Objects.equals(libre.getIdUnidad(), unidad.getIdUnidad())) {
                return true;
            }
        }
        return false;
    }

    private void recordar() {
        consultados.put(solicitudActual.getFolio(), new Object[]{solicitudActual, contratacionActual, cotizacionContratacion});
    }

    // La cotización de la propuesta: el subsistema la arma con el equipo, el periodo y los accesorios propuestos
    private boolean hayCotizacion() {
        if (cotizacionActual != null) {
            return true;
        }
        if (solicitudActual.getEquipoPropuesto() == null || solicitudActual.getPeriodo() == null) {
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
        if (solicitudActual.getRequisitos() == null || solicitudActual.getRequisitos().isEmpty()) {
            solicitudActual.setRequisitos(requisitosParaMarcar());
        }
        return true;
    }

    // Lo que la pantalla de requisitos le pide marcar al asesor; el subsistema decide si se cumplen
    private List<RequisitoRentaDTO> requisitosParaMarcar() {
        List<RequisitoRentaDTO> requisitos = new ArrayList<>();
        requisitos.add(new RequisitoRentaDTO(IDENTIFICACION, true, "Cumplida", null));
        requisitos.add(new RequisitoRentaDTO(DEPOSITO, true, "Cubierto", cotizacionActual.getDepositoGarantia()));
        return requisitos;
    }

    // Las pantallas del flujo necesitan la solicitud que se registró en Solicitud de renta
    private boolean haySolicitud() {
        if (solicitudActual == null || ValidadorPresentacion.textoVacio(solicitudActual.getFolio())) {
            coordinador.mostrarAviso(Mensaje.FALTA_SOLICITUD);
            abrirMenuPrincipal();
            return false;
        }
        if (solicitudActual.getRequerimientos() == null) {
            solicitudActual.setRequerimientos(new ArrayList<>());
        }
        return true;
    }

    // El asesor regresó a modificar la solicitud: se queda lo que ya había capturado después de registrarla
    private void conservarLoCapturado(SolicitudRentaDTO nueva) {
        if (solicitudActual == null || ValidadorPresentacion.textoVacio(solicitudActual.getFolio())) {
            return;
        }
        nueva.setFolio(solicitudActual.getFolio());
        List<RequerimientoTecnicoDTO> requerimientos = ValidadorPresentacion.copia(solicitudActual.getRequerimientos());
        String terreno = ValidadorPresentacion.texto(nueva.getRequerimientos(), ValidadorPresentacion.TERRENO);
        if (!ValidadorPresentacion.textoVacio(terreno)) {
            ValidadorPresentacion.capturar(requerimientos, ValidadorPresentacion.TERRENO, terreno);
        }
        nueva.setRequerimientos(requerimientos);
        nueva.setRequisitos(solicitudActual.getRequisitos());
        nueva.setUnidad(solicitudActual.getUnidad());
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

    private boolean equipoTieneAccesorio(List<AccesorioDTO> accesorios, AccesorioDTO buscado) {
        if (accesorios == null) {
            return false;
        }
        for (AccesorioDTO accesorio : accesorios) {
            if (accesorio != null && Objects.equals(accesorio.getIdAccesorio(), buscado.getIdAccesorio())) {
                return true;
            }
        }
        return false;
    }

    // Una copia del equipo con los accesorios de la propuesta, para que las pantallas muestren lo que se propuso
    private EquipoDTO conAccesorios(EquipoDTO equipo, List<AccesorioDTO> accesorios) {
        if (equipo == null) {
            return null;
        }
        return new EquipoDTO(equipo.getIdEquipo(), equipo.getMarca(), equipo.getModelo(), equipo.getPotencia(), equipo.getPeso(),
                equipo.getAnchoOperacion(), equipo.getProfundidadExcavacion(), equipo.getCostoDiario(),
                accesorios == null ? new ArrayList<>() : new ArrayList<>(accesorios), equipo.getDepositoGarantia());
    }
}
