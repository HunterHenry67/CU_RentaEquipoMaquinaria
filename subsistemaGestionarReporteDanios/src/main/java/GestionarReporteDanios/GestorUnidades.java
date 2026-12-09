/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionarReporteDanios;

import DTO_negocio.UnidadFisicaDTO;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import objetosNegocio.BO.IReporteDanioBO;
import objetosNegocio.BO.IUnidadFisicaBO;

/**
 *
 * @author BALAMRUSH
 */
public class GestorUnidades {

    private IUnidadFisicaBO unidadBO;
    private IReporteDanioBO reporteDanioBO;

    public GestorUnidades(IUnidadFisicaBO unidadBO, IReporteDanioBO reporteDanioBO) {
        this.unidadBO = unidadBO;
        this.reporteDanioBO = reporteDanioBO;
    }

    List<UnidadFisicaDTO> buscarPorFiltro(String unidad, String modelo, String estado) {
        return filtrarUnidades(unidadBO.obtenerUnidades(), unidad, modelo, estado);
    }

    List<UnidadFisicaDTO> filtrarUnidades(List<UnidadFisicaDTO> unidades, String unidad, String modelo, String estado) {
        List<UnidadFisicaDTO> filtradas = new ArrayList<>();
        if (unidades == null) {
            return filtradas;
        }
        for (UnidadFisicaDTO u : unidades) {
            if (coincide(u.getNumeroEconomico(), unidad) && coincide(u.getModelo(), modelo) && coincideEstado(u.getEstadoUnidad(), estado)) {
                u.setCantidadReportes(reporteDanioBO.contarPorUnidad(u.getIdUnidad()));
                filtradas.add(u);
            }
        }
        return filtradas;
    }
    
    UnidadFisicaDTO obtenerUnidad(Long idUnidad){
        if(idUnidad == null){
            return null;
        } 
        for(UnidadFisicaDTO u: unidadBO.obtenerUnidades()){
            if(idUnidad.equals(u.getIdUnidad())){
                u.setCantidadReportes(reporteDanioBO.contarPorUnidad(u.getIdUnidad()));
                return u;
            }
        }
        return null;
    }

    boolean cambiarEstado(Long idUnidad, String estado) {
        return unidadBO.cambiarEstado(idUnidad, estado);
    }

    
    private boolean textoVacio(String texto) {
        return texto == null || texto.isBlank();
    }

    private String sinAcentos(String texto) {
        if (texto == null) {
            return "";
        }
        return Normalizer.normalize(texto, Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase().trim();
    }

    private boolean coincide(String dato, String filtro) {
        return textoVacio(filtro) || sinAcentos(dato).contains(sinAcentos(filtro));
    }

    private boolean coincideEstado(String dato, String filtro) {
        return textoVacio(filtro) || "todos".equals(sinAcentos(filtro)) || sinAcentos(dato).equals(sinAcentos(filtro));
    }

}
