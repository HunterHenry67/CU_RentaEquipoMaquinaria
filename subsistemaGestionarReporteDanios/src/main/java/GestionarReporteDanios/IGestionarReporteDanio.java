/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package GestionarReporteDanios;

import DTO_negocio.DetalleDanioDTO;
import DTO_negocio.ReporteDanioDTO;
import DTO_negocio.UnidadFisicaDTO;
import ExcepcionesDanios.NegocioException;
import java.util.List;

/**
 *
 * @author BALAMRUSH
 */
public interface IGestionarReporteDanio {
    
    public abstract List<UnidadFisicaDTO> buscarEquipoPorFiltro(String unidad, String medida, String estado);
    
    public abstract boolean registrarReporteDanio(ReporteDanioDTO reporteDanio) throws NegocioException;
    
    public abstract ReporteDanioDTO registrarNuevoDetalleDanio(String idReporteDanio, DetalleDanioDTO detalle) throws NegocioException;
    
    public abstract ReporteDanioDTO seleccionarUnidad(Long idUnidad);
    
    public abstract boolean cancelarReporteDanio(String idReporte);
}
