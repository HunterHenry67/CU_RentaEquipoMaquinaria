/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package BOs;

import java.util.List;
import objetosdto.EquipoDTO;

/**
 *
 * @author BALAMRUSH
 */
public interface IEquipoBO {
    
    public abstract List<EquipoDTO> buscarEquiposPorNombre(String nombreEquipo);
    
    public abstract EquipoDTO buscarEquipoPorId(Long id);
}
