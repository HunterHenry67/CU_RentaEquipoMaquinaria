/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionarReporteDanios;

import DTO_negocio.ReporteDanioDTO;
import DTO_negocio.UnidadFisicaDTO;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import objetosNegocio.BO.IReporteDanioBO;

/**
 *
 * @author BALAMRUSH
 */
public class GestorReporteDanio {
    
    private IReporteDanioBO reporteDanioBO;
    private final List<ReporteDanioDTO> reportesTemporales = new ArrayList<>();
    private final Map<String, Long> guardados = new HashMap<>();
    public int numReporte = 0;
    
    GestorReporteDanio(IReporteDanioBO reporteDanioBO) {
        this.reporteDanioBO = reporteDanioBO;
    }
    
    ReporteDanioDTO iniciarReporte(UnidadFisicaDTO unidad){
        numReporte ++;
        ReporteDanioDTO nuevoReporte = new ReporteDanioDTO();
        nuevoReporte.setIdRegistroDanio("RD-"+ numReporte);
        nuevoReporte.setEstado(estado);
    }
    
    
    
}
