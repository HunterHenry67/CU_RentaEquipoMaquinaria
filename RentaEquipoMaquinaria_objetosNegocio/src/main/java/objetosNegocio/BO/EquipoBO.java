/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import dominio.EquipoEntidad;
import objetosNegocio.mappers.EquipoMapper;
import DAO.IAlmacenTemporal;
import java.util.ArrayList;
import java.util.List;
import DTO_negocio.EquipoDTO;

/**
 *
 * @author BALAMRUSH
 */
public class EquipoBO implements IEquipoBO{

    
    private IAlmacenTemporal almacenTemporal;
    
    public EquipoBO(IAlmacenTemporal almacenTemporal){
        this.almacenTemporal = almacenTemporal;
    }
    
    @Override
    public List<EquipoDTO> buscarEquiposPorNombre(String nombreEquipo) {
        List<EquipoDTO> equipos = new ArrayList<>();
        for(EquipoEntidad entidad: almacenTemporal.buscarEquipos(nombreEquipo)){
            equipos.add(EquipoMapper.aDTO(entidad));
        }
        return equipos;
    }

    @Override
    public EquipoDTO buscarEquipoPorId(Long id) {
        return EquipoMapper.aDTO(almacenTemporal.buscarEquipoPorId(id));
    }
    
}
