/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package admContratacionRenta;

import DTO_negocio.EquipoDTO;
import DTO_negocio.EvaluacionTecnicaDTO;
import DTO_negocio.PeriodoSolicitadoDTO;
import DTO_negocio.UnidadFisicaDTO;
import java.util.ArrayList;
import java.util.List;
import objetosNegocio.BO.IEquipoBO;
import objetosNegocio.BO.IUnidadFisicaBO;

/**
 * Catálogo de equipos, sus accesorios y las unidades libres en un periodo.
 */
class GestorDisponibilidad {

    private final IEquipoBO equipoBO;
    private final IUnidadFisicaBO unidadFisicaBO;

    GestorDisponibilidad(IEquipoBO equipoBO, IUnidadFisicaBO unidadFisicaBO) {
        this.equipoBO = equipoBO;
        this.unidadFisicaBO = unidadFisicaBO;
    }

    List<EquipoDTO> buscarPorNombre(String nombreEquipo) {
        return equipoBO.buscarEquiposPorNombre(nombreEquipo);
    }

    // El recomendado y la alternativa, cada uno con sus accesorios del catálogo
    List<EquipoDTO> listarAccesorios(EvaluacionTecnicaDTO evaluacion) {
        List<EquipoDTO> equipos = new ArrayList<>();
        for (EquipoDTO equipo : new EquipoDTO[]{evaluacion.getRecomendado(), evaluacion.getAlternativo()}) {
            if (equipo != null) {
                equipos.add(new EquipoDTO(equipo.getIdEquipo(), equipo.getMarca(), equipo.getModelo(), equipo.getPotencia(),
                        equipo.getPeso(), equipo.getAnchoOperacion(), equipo.getProfundidadExcavacion(), equipo.getCostoDiario(),
                        equipoBO.buscarAccesoriosPorEquipo(equipo.getIdEquipo()), equipo.getDepositoGarantia()));
            }
        }
        return equipos;
    }

    List<UnidadFisicaDTO> unidadesLibres(EquipoDTO equipo, PeriodoSolicitadoDTO periodo) {
        if (equipo == null || equipo.getIdEquipo() == null) {
            return new ArrayList<>();
        }
        return unidadFisicaBO.buscarUnidadesDisponibles(equipo.getIdEquipo(), periodo);
    }

    boolean unidadDisponible(UnidadFisicaDTO unidad, PeriodoSolicitadoDTO periodo) {
        return unidad != null && unidadFisicaBO.estaDisponible(unidad.getIdUnidad(), periodo);
    }

    boolean apartarUnidad(UnidadFisicaDTO unidad, PeriodoSolicitadoDTO periodo) {
        return unidad != null && unidadFisicaBO.apartarUnidad(unidad.getIdUnidad(), periodo);
    }

    boolean liberarUnidad(UnidadFisicaDTO unidad, PeriodoSolicitadoDTO periodo) {
        return unidad != null && unidadFisicaBO.liberarUnidad(unidad.getIdUnidad(), periodo);
    }
}
