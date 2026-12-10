/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.OcupacionUnidadDTO;
import dominio.UnidadFisicaEntidad;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import objetosNegocio.mappers.OcupacionMapper;

/**
 *
 * @author alexg
 */
public class OcupacionUnidadBO implements IOcupacionUnidadBO {

    private final IAlmacenTemporal almacen;

    public OcupacionUnidadBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    @Override
    public List<OcupacionUnidadDTO> consultarOcupaciones(Long idUnidad) {

        UnidadFisicaEntidad unidad = almacen.buscarUnidadPorId(idUnidad);

        if (unidad == null) {
            return new ArrayList<>();
        }

        return OcupacionMapper.aDTOLista(unidad.getOcupaciones());
    }

    @Override
    public boolean existeConflicto(Long idUnidad, LocalDate fechaInicio, LocalDate fechaFin) {

        List<OcupacionUnidadDTO> ocupaciones = consultarOcupaciones(idUnidad);

        for (OcupacionUnidadDTO ocupacion : ocupaciones) {

            if (ocupacion.getFechaInicio() != null && ocupacion.getFechaFin() != null && !ocupacion.getFechaInicio().isAfter(fechaFin) && !ocupacion.getFechaFin().isBefore(fechaInicio)) {

                return true;
            }
        }

        return false;
    }

    @Override
    public boolean registrarOcupacion(Long idUnidad, OcupacionUnidadDTO ocupacion) {

        if (idUnidad == null || ocupacion == null || ocupacion.getFechaInicio() == null || ocupacion.getFechaFin() == null || ocupacion.getFechaFin().isBefore(ocupacion.getFechaInicio())) {

            return false;
        }

        UnidadFisicaEntidad unidad = almacen.buscarUnidadPorId(idUnidad);

        if (unidad == null) {
            return false;
        }

        if (existeConflicto(idUnidad, ocupacion.getFechaInicio(), ocupacion.getFechaFin())) {

            return false;
        }

        unidad.getOcupaciones().add(OcupacionMapper.aEntidad(ocupacion));

        almacen.actualizarUnidad(unidad);

        return true;
    }
}
