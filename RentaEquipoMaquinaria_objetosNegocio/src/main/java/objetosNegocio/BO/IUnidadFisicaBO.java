/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DTO_negocio.PeriodoSolicitadoDTO;
import DTO_negocio.UnidadFisicaDTO;
import java.util.List;

public interface IUnidadFisicaBO {

    List<UnidadFisicaDTO> buscarUnidadesDisponibles(Long idEquipo, PeriodoSolicitadoDTO periodo);

    boolean estaDisponible(Long idUnidad, PeriodoSolicitadoDTO periodo);

    boolean apartarUnidad(Long idUnidad, PeriodoSolicitadoDTO periodo);

    boolean liberarUnidad(Long idUnidad, PeriodoSolicitadoDTO periodo);

    List<UnidadFisicaDTO> obtenerUnidadesDeEquipo(Long idEquipo);

    String obtenerEstadoUnidad(Long idUnidad);

    void actualizarEstadoUnidad(Long idUnidad, String estado);

    List<UnidadFisicaDTO> consultarUnidadesPorPeriodo(Long idEquipo, PeriodoSolicitadoDTO periodo);
}
