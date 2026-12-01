/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package objetosNegocio.BO;

import DTO_negocio.CotizacionDTO;

/**
 *
 * @author rafaelgb
 */
public interface ICotizacionBO {

    /**
     * 
     */
    public abstract CotizacionDTO registrarCotizacion(String folio, CotizacionDTO cotizacion);

    /**
     * 
     */
    public abstract CotizacionDTO buscarPorFolio(String folio);
}
