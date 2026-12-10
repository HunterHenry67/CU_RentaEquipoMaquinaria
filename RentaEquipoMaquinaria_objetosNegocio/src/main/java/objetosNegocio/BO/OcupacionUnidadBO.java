package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.OcupacionUnidadDTO;
import dominio.OcupacionUnidadEntidad;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import objetosNegocio.mappers.OcupacionMapper;

/**
 * Ocupaciones de una unidad que siguen vigentes hoy (rentas o mantenimientos en curso).
 */
public class OcupacionUnidadBO implements IOcupacionUnidadBO {

    private static OcupacionUnidadBO instance;
    private final IAlmacenTemporal almacen;

    private OcupacionUnidadBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    public static IOcupacionUnidadBO getInstance() {
        if (instance == null) {
            instance = new OcupacionUnidadBO();
        }
        return instance;
    }

    @Override
    public List<OcupacionUnidadDTO> consultarOcupaciones(Long idUnidad) {
        List<OcupacionUnidadEntidad> vigentes = new ArrayList<>();
        LocalDate hoy = LocalDate.now();
        for (OcupacionUnidadEntidad ocupacion : almacen.consultarOcupaciones(idUnidad)) {
            if (ocupacion.getFechaInicio() != null && ocupacion.getFechaFin() != null
                    && !hoy.isBefore(ocupacion.getFechaInicio()) && !hoy.isAfter(ocupacion.getFechaFin())) {
                vigentes.add(ocupacion);
            }
        }
        return OcupacionMapper.aDTOLista(vigentes);
    }
}
