/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DAO.IAlmacenTemporal;
import DTO_negocio.CotizacionDTO;

/**
 * 
 *
 * @author rafaelgb
 */
public class CotizacionBO implements ICotizacionBO {

    private IAlmacenTemporal almacenTemporal;

    public CotizacionBO(IAlmacenTemporal almacenTemporal) {
        this.almacenTemporal = almacenTemporal;
    }

    @Override
    public CotizacionDTO registrarCotizacion(String folio, CotizacionDTO cotizacion) {
        if (folio == null || folio.isBlank() || cotizacion == null) {
            return null;
        }
        cotizacion.setFolioSolicitud(folio);
        CotizacionDTO anterior = almacenTemporal.buscarCotizacionPorFolio(folio);
        if (anterior == null) {
            return almacenTemporal.registrarCotizacion(cotizacion);
        }
        cotizacion.setIdCotizacion(anterior.getIdCotizacion());
        almacenTemporal.actualizarCotizacion(cotizacion);
        return almacenTemporal.buscarCotizacionPorFolio(folio);
    }

    @Override
    public CotizacionDTO buscarPorFolio(String folio) {
        if (folio == null || folio.isBlank()) {
            return null;
        }
        return almacenTemporal.buscarCotizacionPorFolio(folio);
    }

}
