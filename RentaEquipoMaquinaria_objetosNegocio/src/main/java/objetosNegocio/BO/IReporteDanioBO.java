/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package objetosNegocio.BO;
import DTO_negocio.ReporteDanioDTO;

/**
 *
 * @author BALAMRUSH
 */
public interface IReporteDanioBO {
    
    public abstract boolean registrarReporte(ReporteDanioDTO reporte);
    
    public abstract boolean cancelarReporte(ReporteDanioDTO reporte);
    
    public abstract int contarPorUnidad(Long idUnidad);
}
