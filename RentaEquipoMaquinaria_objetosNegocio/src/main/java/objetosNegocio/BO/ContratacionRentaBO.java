/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.ContratacionRentaDTO;
import objetosNegocio.mappers.ContratacionRentaMapper;

public class ContratacionRentaBO implements IContratacionRentaBO {

    private final IAlmacenTemporal almacen;

    public ContratacionRentaBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    @Override
    public ContratacionRentaDTO registrarContratacion(ContratacionRentaDTO contratacion) {
        if (contratacion == null) {
            return null;
        }
        return ContratacionRentaMapper.aDTO(almacen.registrarContratacion(ContratacionRentaMapper.aEntidad(null, contratacion)));
    }

    @Override
    public boolean cancelarContratacion(Long idContratacion) {
        return almacen.eliminarContratacion(idContratacion);
    }
}
