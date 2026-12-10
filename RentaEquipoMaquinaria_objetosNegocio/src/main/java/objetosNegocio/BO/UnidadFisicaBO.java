/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.PeriodoSolicitadoDTO;
import DTO_negocio.UnidadFisicaDTO;
import dominio.OcupacionUnidadEntidad;
import dominio.UnidadFisicaEntidad;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import objetosNegocio.mappers.OcupacionMapper;
import objetosNegocio.mappers.UnidadFisicaMapper;

public class UnidadFisicaBO implements IUnidadFisicaBO {

    private final IAlmacenTemporal almacen;

    public UnidadFisicaBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    @Override
    public List<UnidadFisicaDTO> buscarUnidadesDisponibles(Long idEquipo, PeriodoSolicitadoDTO periodo) {
        List<UnidadFisicaDTO> disponibles = new ArrayList<>();
        for (UnidadFisicaEntidad unidad : almacen.obtenerUnidadesDeEquipo(idEquipo)) {
            if (libre(unidad, periodo)) {
                UnidadFisicaDTO dto = UnidadFisicaMapper.aDTO(unidad);
                dto.setEstadoUnidad("Disponible");
                dto.setOcupaciones(new ArrayList<>());
                disponibles.add(dto);
            }
        }
        return disponibles;
    }

    @Override
    public boolean estaDisponible(Long idUnidad, PeriodoSolicitadoDTO periodo) {
        UnidadFisicaEntidad unidad = almacen.buscarUnidadPorId(idUnidad);
        return unidad != null && libre(unidad, periodo);
    }

    @Override
    public boolean apartarUnidad(Long idUnidad, PeriodoSolicitadoDTO periodo) {
        UnidadFisicaEntidad unidad = almacen.buscarUnidadPorId(idUnidad);
        if (unidad == null || !libre(unidad, periodo)) {
            return false;
        }
        OcupacionUnidadEntidad renta = new OcupacionUnidadEntidad();
        renta.setFechaInicio(periodo.getFechaInicio());
        renta.setFechaFin(periodo.getFechaFin());
        renta.setMotivoOcupacion("Renta");
        renta.setEstadoOcupacion("Confirmada");
        unidad.getOcupaciones().add(renta);
        almacen.actualizarUnidad(unidad);
        return true;
    }

    @Override
    public boolean liberarUnidad(Long idUnidad, PeriodoSolicitadoDTO periodo) {
        UnidadFisicaEntidad unidad = almacen.buscarUnidadPorId(idUnidad);
        if (unidad == null || periodo == null) {
            return false;
        }
        boolean quitada = unidad.getOcupaciones().removeIf(o -> "Renta".equals(o.getMotivoOcupacion())
                && Objects.equals(o.getFechaInicio(), periodo.getFechaInicio()) && Objects.equals(o.getFechaFin(), periodo.getFechaFin()));
        almacen.actualizarUnidad(unidad);
        return quitada;
    }

    private boolean libre(UnidadFisicaEntidad unidad, PeriodoSolicitadoDTO periodo) {
        if (periodo == null || periodo.getFechaInicio() == null || periodo.getFechaFin() == null) {
            return false;
        }
        for (OcupacionUnidadEntidad ocupacion : unidad.getOcupaciones()) {
            if (cruza(ocupacion.getFechaInicio(), ocupacion.getFechaFin(), periodo.getFechaInicio(), periodo.getFechaFin())) {
                return false;
            }
        }
        return true;
    }

    private boolean cruza(LocalDate inicio, LocalDate fin, LocalDate desde, LocalDate hasta) {
        return inicio != null && fin != null && !inicio.isAfter(hasta) && !fin.isBefore(desde);
    }

    @Override
    public List<UnidadFisicaDTO> obtenerUnidadesDeEquipo(Long idEquipo) {

        return UnidadFisicaMapper.aDTOLista(almacen.obtenerUnidadesDeEquipo(idEquipo));
    }

    @Override
    public String obtenerEstadoUnidad(Long idUnidad) {

        UnidadFisicaEntidad unidad = almacen.buscarUnidadPorId(idUnidad);

        if (unidad == null) {
            return null;
        }

        return unidad.getEstadoUnidad();
    }

    @Override
    public void actualizarEstadoUnidad(Long idUnidad, String estado) {

        UnidadFisicaEntidad unidad = almacen.buscarUnidadPorId(idUnidad);

        if (unidad != null) {

            unidad.setEstadoUnidad(estado);

            almacen.actualizarUnidad(unidad);
        }
    }

    @Override
    public List<UnidadFisicaDTO> consultarUnidadesPorPeriodo(Long idEquipo, PeriodoSolicitadoDTO periodo) {

        List<UnidadFisicaDTO> unidades = new ArrayList<>();

        if (periodo == null || periodo.getFechaInicio() == null || periodo.getFechaFin() == null || periodo.getFechaFin().isBefore(periodo.getFechaInicio())) {

            return unidades;
        }

        for (UnidadFisicaEntidad unidad : almacen.obtenerUnidadesDeEquipo(idEquipo)) {

            UnidadFisicaDTO dto = UnidadFisicaMapper.aDTO(unidad);

            List<OcupacionUnidadEntidad> conflictos = new ArrayList<>();

            String estado = "Disponible";

            for (OcupacionUnidadEntidad ocupacion : unidad.getOcupaciones()) {

                if (cruza(ocupacion.getFechaInicio(), ocupacion.getFechaFin(), periodo.getFechaInicio(), periodo.getFechaFin())) {

                    conflictos.add(ocupacion);

                    if ("Mantenimiento preventivo".equals(ocupacion.getMotivoOcupacion())) {

                        estado = "En mantenimiento";

                    } else if (!"En mantenimiento".equals(estado)) {

                        estado = "Ocupada";
                    }
                }
            }

            dto.setEstadoUnidad(estado);

            dto.setOcupaciones(OcupacionMapper.aDTOLista(conflictos));

            unidades.add(dto);
        }

        return unidades;
    }
}
