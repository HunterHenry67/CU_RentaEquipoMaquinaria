/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionarReporteDanios;

import DTO_negocio.DetalleDanioDTO;
import DTO_negocio.ReporteDanioDTO;
import DTO_negocio.UnidadFisicaDTO;
import java.util.List;

/**
 *
 * @author BALAMRUSH
 */
public class GestionarReporteDanios implements IGestionarReporteDanio{

    private GestorReporteDanio reporteDanio;
    private GestorUnidades unidades;
    
    @Override
    public List<UnidadFisicaDTO> buscarEquipoPorFiltro(String unidad, String medida, String estado) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean registrarReporteDanio(ReporteDanioDTO reporteDanio) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean registrarNuevoDetalleDanio(Long idReporteDanio, DetalleDanioDTO detalle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public UnidadFisicaDTO seleccionarUnidad(Long idUnidad) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean cancelarReporteDanio() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
