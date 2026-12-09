/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionarReporteDanios;

import DTO_negocio.DetalleDanioDTO;
import DTO_negocio.ReporteDanioDTO;
import DTO_negocio.UnidadFisicaDTO;
import ExcepcionesDanios.NegocioException;
import java.util.ArrayList;
import java.util.List;
import objetosNegocio.BO.IReporteDanioBO;

/**
 *
 * @author BALAMRUSH
 */
public class GestorReporteDanio {
    
    private IReporteDanioBO reporteDanioBO;
    private final List<ReporteDanioDTO> reportesTemporales = new ArrayList<>();
    public int numReporte = 0;
    
    GestorReporteDanio(IReporteDanioBO reporteDanioBO) {
        this.reporteDanioBO = reporteDanioBO;
    }
    
    ReporteDanioDTO iniciarReporte(UnidadFisicaDTO unidad){
        numReporte ++;
        ReporteDanioDTO nuevoReporte = new ReporteDanioDTO();
        nuevoReporte.setIdRepote("RD-" + numReporte);;
        nuevoReporte.setUnidad(unidad);
        nuevoReporte.setEstado(unidad.getEstadoUnidad());
        nuevoReporte.setDetalles(new ArrayList<>());
        reportesTemporales.add(nuevoReporte);
        return nuevoReporte;
    }
    
    ReporteDanioDTO agregarDetalle(String idReporte, DetalleDanioDTO detallDanio) throws NegocioException{
        ReporteDanioDTO reporte = obtenerTemporal(idReporte);
        if(reporte == null){
            throw new NegocioException("El reporte no existe.");
        }
        if(!validarDetalle(detallDanio)){
            throw new NegocioException("El detalle está incompleto.");
        }
        DetalleDanioDTO nuevoDetalle = new DetalleDanioDTO();
        nuevoDetalle.setIdDetalleDannio(null);
        nuevoDetalle.setNombre(detallDanio.getNombre().trim());
        nuevoDetalle.setPrioridad(detallDanio.getPrioridad());
        nuevoDetalle.setGravedad(detallDanio.getGravedad());
        nuevoDetalle.setDescripcion(detallDanio.getDescripcion().trim());
        reporte.getDetalles().add(nuevoDetalle);
        return reporte;
    }
    
    boolean registrarReporte(ReporteDanioDTO reporte) throws NegocioException{
        if(reporte == null){
            throw new NegocioException("Faltan datos por llenar en el reporte.");
        }
        ReporteDanioDTO reporteSeleccionado = obtenerTemporal(reporte.getIdReporte());
        if(reporteSeleccionado == null){
            throw new NegocioException("El reporte no existe.");
        }
        reporteSeleccionado.setEstado(reporte.getEstado());
        if(!validarReporte(reporteSeleccionado)){
            throw new NegocioException("Debe registrar al menos un detalle de daño y elegir el estado");
        }
        return reporteDanioBO.registrarReporte(reporteSeleccionado);
    }
    boolean cancelar(String idReporte){
        ReporteDanioDTO reporte = obtenerTemporal(idReporte);
        if(reporte == null){
            return false;
        }
        return reportesTemporales.remove(reporte);
    }
      
    private ReporteDanioDTO obtenerTemporal(String idReporte){
        for(ReporteDanioDTO reporte: reportesTemporales){
            if(reporte.getIdReporte().equals(idReporte)){
                return reporte;
            }
        }
        return null;
    }
    
    private boolean validarReporte(ReporteDanioDTO reporte){
        return reporte != null && reporte.getUnidad() != null && !vacio(reporte.getEstado()) && reporte.getDetalles() != null && !reporte.getDetalles().isEmpty();
    }
    private boolean validarDetalle(DetalleDanioDTO detalle){
        return detalle != null && !vacio(detalle.getNombre()) && !vacio(detalle.getPrioridad()) && !vacio(detalle.getGravedad()) && !vacio(detalle.getDescripcion());
    }
    
    private boolean vacio(String texto) {
        return texto == null || texto.isBlank();
    }
    
    
}
