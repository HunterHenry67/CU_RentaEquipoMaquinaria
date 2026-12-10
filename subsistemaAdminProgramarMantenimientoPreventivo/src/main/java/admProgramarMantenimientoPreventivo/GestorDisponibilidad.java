/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package admProgramarMantenimientoPreventivo;

import DTO_negocio.EquipoDTO;
import DTO_negocio.UnidadFisicaDTO;
import java.util.List;
import objetosNegocio.BO.IEquipoBO;
import objetosNegocio.BO.IUnidadFisicaBO;

/**
 *
 * @author alexg
 */
public class GestorDisponibilidad {

    private final IEquipoBO equipoBO;
    private final IUnidadFisicaBO unidadFisicaBO;

    public GestorDisponibilidad(IEquipoBO equipoBO, IUnidadFisicaBO unidadFisicaBO) {

        this.equipoBO = equipoBO;
        this.unidadFisicaBO = unidadFisicaBO;
    }

    public List<EquipoDTO> consultarEquipos() {
        return equipoBO.obtenerCatalogo();
    }

    public List<UnidadFisicaDTO> consultarUnidades(Long idEquipo) {
        return unidadFisicaBO.obtenerUnidadesDeEquipo(idEquipo);
    }

    public String verificarDisponibilidad(Long idUnidad) {

        return unidadFisicaBO.obtenerEstadoUnidad(idUnidad);
    }
}
