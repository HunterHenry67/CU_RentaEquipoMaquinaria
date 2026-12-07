/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionarReporteDanios;

import DTO_negocio.DetalleDanioDTO;
import DTO_negocio.ReporteDanioDTO;
import DTO_negocio.UnidadFisicaDTO;
import Excepciones.NegocioException;
import java.util.List;

/**
 *
 * @author BALAMRUSH
 */
public class GestionarReporteDanios implements IGestionarReporteDanio{

    private GestorReporteDanio gestorReporteDanios;
    private GestorUnidades gestorUnidades;
    
    public GestionarReporteDanios(GestorReporteDanio gestorReporteDanio, GestorUnidades gestorUnidades){
        this.gestorReporteDanios = gestorReporteDanio;
        this.gestorUnidades = gestorUnidades;
    }
    
    @Override
    public List<UnidadFisicaDTO> buscarEquipoPorFiltro(String unidad, String medida, String estado) {
        return gestorUnidades.buscarPorFiltro(unidad, medida, estado);
    }

    @Override
    public boolean registrarReporteDanio(ReporteDanioDTO reporteDanio) throws NegocioException{
        return gestorReporteDanios.registrarReporte(reporteDanio);
    }

    @Override
    public ReporteDanioDTO registrarNuevoDetalleDanio(String idReporteDanio, DetalleDanioDTO detalle) throws NegocioException{
        return gestorReporteDanios.agregarDetalle(idReporteDanio, detalle);
    }

    @Override
    public ReporteDanioDTO seleccionarUnidad(Long idUnidad) {
        UnidadFisicaDTO unidadSeleccionada = gestorUnidades.obtenerUnidad(idUnidad);
        if(idUnidad == null){
            return null;
        }
        return gestorReporteDanios.iniciarReporte(unidadSeleccionada);
    }

    @Override
    public boolean cancelarReporteDanio(String idReporte) {
        return gestorReporteDanios.cancelar(idReporte);
    }
    
}
