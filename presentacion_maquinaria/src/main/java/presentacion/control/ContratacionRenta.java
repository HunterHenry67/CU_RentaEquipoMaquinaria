/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentacion.control;

import DTO_negocio.DetalleDanioDTO;
import DTO_negocio.EquipoDTO;
import DTO_negocio.EquipoSolicitadoDTO;
import DTO_negocio.RequerimientoTecnicoDTO;
import DTO_negocio.SolicitudRentaDTO;
import DTO_negocio.UsuarioDTO;
import admContratacionRenta.IAdminContratacionRenta;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import presentacion.mensajes.Mensaje;
import subsistemaInicioSesion.ISubsistemaInicioSesion;


public class ContratacionRenta implements IContratacionRenta {

    private final IAdminContratacionRenta subsistemaAdminCon;
    private final ISubsistemaInicioSesion subsistemaSesion;
    private ICoordinadorAplicacion coordinador;
    private UsuarioDTO usuario;
    private SolicitudRentaDTO solicitudActual;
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
        coordinador.mostrarMenuPrincipal();
    }

    @Override
    public void abrirBusquedaEquipo() {
        coordinador.mostrarBusquedaEquipo(subsistemaAdminCon.buscarEquipo(""));
    }

    @Override
    public void abrirRegistroReporteDanio() {
       // coordinador.mostrarRegistrarReporteDanio(detalles);
    }

    @Override
    public void abrirRegistroDetalleDanio() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    @Override
    public void dejarOperacion() {
        if (coordinador.confirmar(Mensaje.CONFIRMAR_DEJAR_OPERACION)) {
            abrirMenuPrincipal();
        }
    }

   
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
    public void buscarEquipos(String texto) {
        List<EquipoDTO> encontrados = subsistemaAdminCon.buscarEquipo(ValidadorPresentacion.textoVacio(texto) ? "" : texto.trim());
        // coordinador.mostrarEquiposEncontrados(encontrados);
        if (encontrados.isEmpty()) {
            coordinador.mostrarMensaje(Mensaje.EQUIPO_NO_ENCONTRADO);
        }
    }

    private void conservarLoCapturado(SolicitudRentaDTO nueva) {
        if (solicitudActual == null || ValidadorPresentacion.textoVacio(solicitudActual.getFolio())) {
            return;
        }
        nueva.setFolio(solicitudActual.getFolio());
        List<RequerimientoTecnicoDTO> requerimientos = RequerimientosTecnicos.copia(solicitudActual.getRequerimientos());
        String terreno = RequerimientosTecnicos.texto(nueva.getRequerimientos(), RequerimientosTecnicos.TERRENO);
        if (!ValidadorPresentacion.textoVacio(terreno)) {
            RequerimientosTecnicos.capturar(requerimientos, RequerimientosTecnicos.TERRENO, terreno);
        }
        nueva.setRequerimientos(requerimientos);
        nueva.setRequisitos(solicitudActual.getRequisitos());
        nueva.setUnidad(solicitudActual.getUnidad());
    }

    private EquipoDTO equipoPedido() {
        List<EquipoSolicitadoDTO> pedidos = solicitudActual.getEquiposSolicitados();
        if (pedidos == null || pedidos.isEmpty() || ValidadorPresentacion.textoVacio(pedidos.get(0).getDescripcionEquipo())) {
            return null;
        }
        List<EquipoDTO> encontrados = subsistemaAdminCon.buscarEquipo(pedidos.get(0).getDescripcionEquipo());
        return encontrados.isEmpty() ? null : encontrados.get(0);
    }

    private boolean faltanDatos(Mensaje aviso, String faltan) {
        if (faltan.isEmpty()) {
            return false;
        }
        coordinador.mostrarAviso(aviso, faltan);
        return true;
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

   
}
