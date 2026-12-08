/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package presentacion.control;

import DTO_negocio.DetalleDanioDTO;
import DTO_negocio.ReporteDanioDTO;
import DTO_negocio.UnidadFisicaDTO;
import DTO_negocio.UsuarioDTO;

/**
 *
 * @author BALAMRUSH
 */
public interface IGestionDanios {
    
    public abstract void abrirIniciarSesion();
    
    public void pasarDatosUsuario(UsuarioDTO usuario);
    
    public void abrirMenuPrincipal();
    
    public void abrirBusquedaUnidad();
    
    public void buscarUnidades(String filtro, String texto);
    
    public void seleccionarUnidades(UnidadFisicaDTO unidadSeleccionada);
    
    public void registrarDetalleDanio(DetalleDanioDTO detalle);
    
    public void registrarReporteDanio(ReporteDanioDTO reporte);
    
    public abstract void abrirRegistroReporteDanio();
    
    public abstract void abrirRegistroDetalleDanio();
    
    public abstract void cancelarReporte();
    
    
}
