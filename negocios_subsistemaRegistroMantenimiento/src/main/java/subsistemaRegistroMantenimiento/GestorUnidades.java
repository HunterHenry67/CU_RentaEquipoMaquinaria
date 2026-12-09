package subsistemaRegistroMantenimiento;

import objetosNegocio.BO.DetalleDanioBO;
import objetosNegocio.BO.EquipoBO;
import objetosNegocio.BO.IDetalleDanioBO;
import objetosNegocio.BO.IEquipoBO;
import objetosNegocio.BO.IOcupacionUnidadBO;
import objetosNegocio.BO.IUnidadFisicaBO;
import objetosNegocio.BO.OcupacionUnidadBO;
import objetosNegocio.BO.UnidadFisicaBO;
import DTO_negocio.DetalleDanioDTO;
import DTO_negocio.EquipoDTO;
import DTO_negocio.OcupacionUnidadDTO;
import DTO_negocio.ResultadoSeleccionDTO;
import DTO_negocio.UnidadFisicaDTO;
import java.util.ArrayList;
import java.util.List;

/**
 * Busca las unidades y revisa que la que elige el encargado esté libre.
 */
class GestorUnidades {

    private final IEquipoBO equipoBO = EquipoBO.getInstance();
    private final IUnidadFisicaBO unidadFisicaBO = UnidadFisicaBO.getInstance();
    private final IOcupacionUnidadBO ocupacionUnidadBO = OcupacionUnidadBO.getInstance();
    private final IDetalleDanioBO detalleDanioBO = DetalleDanioBO.getInstance();

    List<UnidadFisicaDTO> buscarUnidades(String estado, String nombreEquipo) {
        List<EquipoDTO> equipos = equipoBO.buscarEquiposPorNombre(nombreEquipo);
        return unidadFisicaBO.buscarUnidades(equipos, estado);
    }

    ResultadoSeleccionDTO seleccionarUnidad(Long idUnidad) {
        UnidadFisicaDTO unidad = unidadFisicaBO.obtenerUnidad(idUnidad);
        List<OcupacionUnidadDTO> ocupaciones = ocupacionUnidadBO.consultarOcupaciones(idUnidad);
        if (!estaLibre(ocupaciones)) {
            return new ResultadoSeleccionDTO(false, motivoOcupacion(ocupaciones), unidad, new ArrayList<>());
        }
        List<DetalleDanioDTO> danos = detalleDanioBO.consultarDanos(idUnidad);
        return new ResultadoSeleccionDTO(true, "", unidad, danos);
    }

    private Boolean estaLibre(List<OcupacionUnidadDTO> ocupaciones) {
        return ocupaciones.isEmpty();
    }

    private String motivoOcupacion(List<OcupacionUnidadDTO> ocupaciones) {
        String motivo = ocupaciones.get(0).getMotivoOcupacion();
        return "La unidad está ocupada (" + (motivo == null ? "renta" : motivo.toLowerCase())
                + "). El mantenimiento se registra cuando la devuelvan.";
    }
}
