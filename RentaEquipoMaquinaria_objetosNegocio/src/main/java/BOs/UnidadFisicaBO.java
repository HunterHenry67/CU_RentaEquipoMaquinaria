/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BOs;

import almacentemporal.IAlmacenTemporal;
import java.util.List;
import objetosdto.UnidadFisicaDTO;

/**
 *
 * @author BALAMRUSH
 */
public class UnidadFisicaBO implements IUnidadFisicaBO{

    private IAlmacenTemporal almacenTemporal;
    
    public UnidadFisicaBO(IAlmacenTemporal almacenTemporal){
        this.almacenTemporal = almacenTemporal;
    }
    
    @Override
    public List<UnidadFisicaDTO> obtenerUnidadesDeEquipo(Long idEquipo) {
        return almacenTemporal.obtenerUnidadesDeEquipo(idEquipo);
    }

    @Override
    public UnidadFisicaDTO buscarPorId(Long idUnidad) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void actualizar(UnidadFisicaDTO unidad) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
