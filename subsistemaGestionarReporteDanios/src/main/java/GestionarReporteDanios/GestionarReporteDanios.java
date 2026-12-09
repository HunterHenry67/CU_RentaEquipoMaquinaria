/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionarReporteDanios;

import DAO.AlmacenTemporal;
import DTO_negocio.DetalleDanioDTO;
import DTO_negocio.ReporteDanioDTO;
import DTO_negocio.UnidadFisicaDTO;
import ExcepcionesDanios.NegocioException;
import java.util.List;
import objetosNegocio.BO.IReporteDanioBO;
import objetosNegocio.BO.IUnidadFisicaBO;
import objetosNegocio.BO.ReporteDanioBO;
import objetosNegocio.BO.UnidadFisicaBO;

/**
 *
 * @author BALAMRUSH
 */
public class GestionarReporteDanios implements IGestionarReporteDanio {

    private GestorReporteDanio gestorReporteDanios;
    private GestorUnidades gestorUnidades;

    public GestionarReporteDanios() {
        IUnidadFisicaBO unidadBO = new UnidadFisicaBO();
        IReporteDanioBO reporteBO = new ReporteDanioBO(AlmacenTemporal.getInstance());
        this.gestorReporteDanios = new GestorReporteDanio(reporteBO);
        this.gestorUnidades = new GestorUnidades(unidadBO, reporteBO);
    }

    @Override
    public List<UnidadFisicaDTO> buscarEquipoPorFiltro(String unidad, String medida, String estado) {
        return gestorUnidades.buscarPorFiltro(unidad, medida, estado);
    }

    @Override
    public boolean registrarReporteDanio(ReporteDanioDTO reporteDanio) throws NegocioException {
        boolean registrado = gestorReporteDanios.registrarReporte(reporteDanio);
        if(registrado && reporteDanio.getUnidad() != null){
            gestorUnidades.cambiarEstado(reporteDanio.getUnidad().getIdUnidad(), reporteDanio.getEstado());
        }
        return registrado;
    }

    @Override
    public ReporteDanioDTO registrarNuevoDetalleDanio(String idReporteDanio, DetalleDanioDTO detalle) throws NegocioException {
        return gestorReporteDanios.agregarDetalle(idReporteDanio, detalle);
    }

    @Override
    public ReporteDanioDTO seleccionarUnidad(Long idUnidad) {
        UnidadFisicaDTO unidadSeleccionada = gestorUnidades.obtenerUnidad(idUnidad);
        if (idUnidad == null) {
            return null;
        }
        return gestorReporteDanios.iniciarReporte(unidadSeleccionada);
    }

    @Override
    public boolean cancelarReporteDanio(String idReporte) {
        return gestorReporteDanios.cancelar(idReporte);
    }

}
