/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package objetosNegocio.BO;

import DTO_negocio.OcupacionUnidadDTO;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author alexg
 */
public interface IOcupacionUnidadBO {

    List<OcupacionUnidadDTO> consultarOcupaciones(Long idUnidad);

    boolean existeConflicto(Long idUnidad, LocalDate fechaInicio, LocalDate fechaFin);

    boolean registrarOcupacion(Long idUnidad, OcupacionUnidadDTO ocupacion);
    
}
