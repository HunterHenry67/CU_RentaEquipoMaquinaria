/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DTO_negocio.AccesorioDTO;
import DTO_negocio.EquipoDTO;
import java.util.List;

public interface IEquipoBO {

    List<EquipoDTO> obtenerCatalogo();

    List<AccesorioDTO> buscarAccesoriosPorEquipo(Long idEquipo);

    List<EquipoDTO> buscarEquiposPorNombre(String nombreEquipo);

    boolean reintegrarAccesorios(List<AccesorioDTO> accesorios);
}
