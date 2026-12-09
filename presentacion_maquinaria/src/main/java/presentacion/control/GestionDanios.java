/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentacion.control;

import DTO_negocio.DetalleDanioDTO;
import DTO_negocio.ReporteDanioDTO;
import DTO_negocio.UnidadFisicaDTO;
import DTO_negocio.UsuarioDTO;
import Excepciones.NegocioException;
import GestionarReporteDanios.IGestionarReporteDanio;
import java.util.List;
import presentacion.mensajes.Mensaje;
import subsistemaInicioSesion.ISubsistemaInicioSesion;

/**
 *
 * @author BALAMRUSH
 */
public class GestionDanios implements IGestionDanios{

    private final IGestionarReporteDanio subsistemaReporteDanio;
    private final ISubsistemaInicioSesion subsistemaInicioSesion;
    private ICoordinadorAplicacion coordinador;
    private UsuarioDTO usuarioActual;
    private ReporteDanioDTO reporteActual;
    
    public GestionDanios(IGestionarReporteDanio subsistemaReporteDanio, ISubsistemaInicioSesion subsistemaInicioSesion){
        this.subsistemaReporteDanio = subsistemaReporteDanio;
        this.subsistemaInicioSesion = subsistemaInicioSesion;
    }
    
    public void setCoordinador(ICoordinadorAplicacion coordinador){
        this.coordinador = coordinador;
    }
    
    @Override
    public void abrirRegistroReporteDanio() {
        coordinador.mostrarRegistrarReporteDanio(reporteActual);
    }

    @Override
    public void abrirRegistroDetalleDanio() {
       coordinador.mostrarRegistroDetalleDanio();
    }

    @Override
    public void abrirIniciarSesion() {
        usuarioActual = null;
        reporteActual = null;
        coordinador.mostrarInicioSesion();
    }

    @Override
    public void pasarDatosUsuario(UsuarioDTO usuario) {
        String faltantes = ValidadorPresentacion.faltantesUsuario(usuario);
        if(!faltantes.isEmpty()){
            coordinador.mostrarAviso(Mensaje.FALTAN_DATOS_SESION, faltantes);
            return;
        }
        usuarioActual = subsistemaInicioSesion.autenticarUsuario(usuario.getCorreo().trim(), usuario.getContrasenia().trim());
        if(usuarioActual == null){
            coordinador.mostrarMensaje(Mensaje.CREDENCIALES_INCORRECTAS);
            return;
        }
        coordinador.mostrarMensaje(Mensaje.SESION_INICIADA);
        abrirMenuPrincipal();
    }

    @Override
    public void abrirMenuPrincipal() {
        descartarReporteActual();
        coordinador.mostrarMenuPrincipal();
    }

    @Override
    public void abrirBusquedaUnidad() {
       coordinador.mostrarBusquedaUnidad(subsistemaReporteDanio.buscarEquipoPorFiltro("", "", ""));
    }

    @Override
    public void buscarUnidades(String filtro, String texto) {
        String valor = ValidadorPresentacion.textoVacio(texto) ? "": texto.trim();
        List<UnidadFisicaDTO> encontradas = switch (filtro == null ? "": filtro){
            case "Unidad" -> subsistemaReporteDanio.buscarEquipoPorFiltro(valor, "", "");
            case "Modelo" -> subsistemaReporteDanio.buscarEquipoPorFiltro("", valor, "");
            case "Estado" -> subsistemaReporteDanio.buscarEquipoPorFiltro("", "", valor);
            default -> subsistemaReporteDanio.buscarEquipoPorFiltro("", "", "");
        };
        coordinador.mostrarBusquedaUnidad(encontradas);
        if(encontradas.isEmpty()){
            coordinador.mostrarMensaje(Mensaje.UNIDAD_NO_ENCONTRADA);
        }
    }

    @Override
    public void seleccionarUnidades(UnidadFisicaDTO unidadSeleccionada) {
        if(unidadSeleccionada == null || unidadSeleccionada.getIdUnidad() == null){
            coordinador.mostrarAviso(Mensaje.UNIDAD_SIN_SELECCIONAR);
            return;
        }
        descartarReporteActual();
        reporteActual = subsistemaReporteDanio.seleccionarUnidad(unidadSeleccionada.getIdUnidad());
        if(reporteActual == null){
            coordinador.mostrarAviso(Mensaje.REPORTE_NO_ENCONTRADO);
            return;
        }
        coordinador.mostrarRegistrarReporteDanio(reporteActual);
    }

    @Override
    public void registrarDetalleDanio(DetalleDanioDTO detalle) {
        if(detalle == null || !ValidadorPresentacion.faltantesDetalle(detalle).isEmpty()){
            coordinador.mostrarAviso(Mensaje.DETALLE_INCOMPLETO);
            return;
        }
        try{
            reporteActual = subsistemaReporteDanio.registrarNuevoDetalleDanio(reporteActual.getIdReporte(), detalle);         
        }catch(NegocioException ex){
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
            return;
        }
        coordinador.mostrarMensaje(Mensaje.DETALLE_REGISTRADO);
        coordinador.mostrarRegistrarReporteDanio(reporteActual);
    }

    @Override
    public void registrarReporteDanio(String estado) {
        if(reporteActual.getDetalles().isEmpty() || !ValidadorPresentacion.textoVacio(estado)){
            coordinador.mostrarAviso(Mensaje.REPORTE_SIN_DETALLES);
            return;
        }
        reporteActual.setEstado(estado);
        try{
            if(!subsistemaReporteDanio.registrarReporteDanio(reporteActual)){
                coordinador.mostrarAviso(Mensaje.ERROR_REGISTRO_REPORTE);
                return;
            }
        }catch(NegocioException ex){
            coordinador.mostrarAviso(Mensaje.ERROR_NEGOCIO, ex.getMessage());
            return;
        }
        reporteActual = null;
        coordinador.mostrarMensaje(Mensaje.REPORTE_REGISTRADO);
        coordinador.mostrarMenuPrincipal();
    }

    @Override
    public void cancelarReporte() {
        if(coordinador.confirmar(Mensaje.CANCELAR_REPORTE)){
            abrirMenuPrincipal();
        }
    }
    
    private void descartarReporteActual() {
        if (reporteActual != null) {
            subsistemaReporteDanio.cancelarReporteDanio(reporteActual.getIdReporte());
            reporteActual = null;
        }
    }
    
}
