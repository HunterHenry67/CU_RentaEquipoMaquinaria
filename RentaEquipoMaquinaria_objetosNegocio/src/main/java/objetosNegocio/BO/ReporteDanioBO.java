/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DAO.IAlmacenTemporal;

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
    public Long registrarReporteBO(ReporteDanioBO reporte) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean cancelarReporte(Long idRegistroDanio) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int contarPorUnidad(Long idUnidad) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
