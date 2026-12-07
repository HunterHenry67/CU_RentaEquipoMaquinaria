/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.ReporteDanioDTO;
import dominio.ReporteDanioEntidad;
import objetosNegocio.mappers.ReporteDanioMapper;

/**
 *
 * @author BALAMRUSH
 */
public class ReporteDanioBO implements IReporteDanioBO{

    private final IAlmacenTemporal almecenTemporal;
    
    public ReporteDanioBO(IAlmacenTemporal almacenTemporal){
        this.almecenTemporal = almacenTemporal;
    }
    
    @Override
    public boolean registrarReporte(ReporteDanioDTO reporte) {
        ReporteDanioEntidad reporteEnt = ReporteDanioMapper.aEntidad(reporte);
        if(reporteEnt == null){
            return false;
        }
        reporte.setIdRegistroDanio(almecenTemporal.registrarReporteDanio(reporteEnt).getIdRegistroDanio());
        return true;
    }

    @Override
    public boolean cancelarReporte(ReporteDanioDTO reporte) {
        if(reporte == null || reporte.getIdRegistroDanio() == null ){
            return false;
        }
        boolean elmiminado = almecenTemporal.eliminarReporteDanio(reporte.getIdRegistroDanio());
        reporte.setIdRegistroDanio(null);
        return true;
    }

    @Override
    public int contarPorUnidad(Long idUnidad) {
        return almecenTemporal.contarReporteDanioPorUnidad(idUnidad);
    }
    
}
