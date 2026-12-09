/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.AccesorioDTO;
import DTO_negocio.EquipoDTO;
import dominio.EquipoEntidad;
import java.util.ArrayList;
import java.util.List;
import objetosNegocio.mappers.AccesorioMapper;
import objetosNegocio.mappers.EquipoMapper;

public class EquipoBO implements IEquipoBO {

    private static EquipoBO instance;
    private final IAlmacenTemporal almacen;

    private EquipoBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    public static IEquipoBO getInstance() {
        if (instance == null) {
            instance = new EquipoBO();
        }
        return instance;
    }

    @Override
    public List<EquipoDTO> obtenerCatalogo() {
        return EquipoMapper.aDTOLista(almacen.obtenerCatalogoEquipo());
    }

    @Override
    public List<AccesorioDTO> buscarAccesoriosPorEquipo(Long idEquipo) {
        EquipoEntidad equipo = almacen.buscarEquipoPorId(idEquipo);
        return equipo == null ? new ArrayList<>() : AccesorioMapper.aDTOLista(equipo.getAccesorios());
    }

    @Override
    public List<EquipoDTO> buscarEquiposPorNombre(String nombreEquipo) {
        return EquipoMapper.aDTOLista(almacen.buscarEquipos(nombreEquipo == null ? "" : nombreEquipo));
    }
}
