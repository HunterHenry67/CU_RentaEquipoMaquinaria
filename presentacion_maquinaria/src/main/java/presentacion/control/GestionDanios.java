/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentacion.control;

import GestionarReporteDanios.IGestionarReporteDanio;
import subsistemaInicioSesion.ISubsistemaInicioSesion;

/**
 *
 * @author BALAMRUSH
 */
public class GestionDanios implements IGestionDanios{

    private final IGestionarReporteDanio subsistemaReporteDanio;
    private final ISubsistemaInicioSesion susbsistemaInicioSesion;
    private ICoordinadorAplicacion coordinador;
    private UsuarioDTO usarioActual;
    private ReporteDanioDTO reporteActual;
    
    public GestionDanios(IGestionarReporteDanio subsistemaReporteDanio, ISubsistemaInicioSesion subsistemaInicioSesion){
        this.subsistemaReporteDanio = subsistemaReporteDanio;
        this.susbsistemaInicioSesion = subsistemaInicioSesion;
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
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
