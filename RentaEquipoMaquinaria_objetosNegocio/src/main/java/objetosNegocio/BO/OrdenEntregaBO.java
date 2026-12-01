/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.OrdenEntregaDTO;
import objetosNegocio.mappers.OrdenEntregaMapper;

public class OrdenEntregaBO implements IOrdenEntregaBO {

    private final IAlmacenTemporal almacen;

    public OrdenEntregaBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    @Override
    public OrdenEntregaDTO registrarOrden(Long idContratacion, OrdenEntregaDTO orden) {
        if (idContratacion == null || orden == null) {
            return null;
        }
        return OrdenEntregaMapper.aDTO(almacen.registrarOrden(idContratacion, OrdenEntregaMapper.aEntidad(orden)));
    }

    @Override
    public OrdenEntregaDTO registrarOrdenRechazo(String folio, OrdenEntregaDTO orden) {
        if (folio == null || orden == null) {
            return null;
        }
        return OrdenEntregaMapper.aDTO(almacen.registrarOrdenRechazo(folio, OrdenEntregaMapper.aEntidad(orden)));
    }
}
