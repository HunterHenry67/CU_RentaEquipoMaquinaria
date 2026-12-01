/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DAO.IAlmacenTemporal;
import java.util.List;
import DTO_negocio.UnidadFisicaDTO;

/**
 *
 * @author BALAMRUSH
 */
public class UnidadFisicaBO implements IUnidadFisicaBO {

    private IAlmacenTemporal almacenTemporal;

    public UnidadFisicaBO(IAlmacenTemporal almacenTemporal) {
        this.almacenTemporal = almacenTemporal;
    }

    @Override
    public List<UnidadFisicaDTO> obtenerUnidadesDeEquipo(Long idEquipo) {
        return almacenTemporal.obtenerUnidadesDeEquipo(idEquipo);
    }

    @Override
    public UnidadFisicaDTO buscarPorId(Long idUnidad) {
        return almacenTemporal.buscarUnidadPorId(idUnidad);
    }

    @Override
    public void actualizar(UnidadFisicaDTO unidad) {
        almacenTemporal.actualizarUnidad(unidad);
    }

}
