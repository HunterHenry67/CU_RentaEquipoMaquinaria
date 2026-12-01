/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.CotizacionDTO;
import objetosNegocio.mappers.CotizacionMapper;

public class CotizacionBO implements ICotizacionBO {

    private final IAlmacenTemporal almacen;

    public CotizacionBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    @Override
    public CotizacionDTO registrarCotizacion(String folio, CotizacionDTO cotizacion) {
        if (folio == null || cotizacion == null) {
            return null;
        }
        CotizacionDTO guardada = CotizacionMapper.aDTO(almacen.registrarCotizacion(CotizacionMapper.aEntidad(folio, cotizacion)));
        guardada.setDecision(cotizacion.getDecision());
        return guardada;
    }

    @Override
    public boolean descartarCotizacion(String folio) {
        return almacen.eliminarCotizacion(folio);
    }
}
