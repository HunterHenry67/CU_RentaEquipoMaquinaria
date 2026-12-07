/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package objetosNegocio.BO;

/**
 *
 * @author BALAMRUSH
 */
public interface IReporteDanioBO {
    
    public abstract Long registrarReporteBO(ReporteDanioBO reporte);
    
    public abstract boolean cancelarReporte(Long idRegistroDanio);
    
    public abstract int contarPorUnidad(Long idUnidad);
}
