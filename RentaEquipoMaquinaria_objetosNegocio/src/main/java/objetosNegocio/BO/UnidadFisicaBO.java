/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.PeriodoSolicitadoDTO;
import DTO_negocio.UnidadFisicaDTO;
import dominio.EquipoEntidad;
import dominio.OcupacionUnidadEntidad;
import dominio.UnidadFisicaEntidad;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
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
    public List<UnidadFisicaDTO> obtenerUnidades() {
        List<UnidadFisicaDTO> todas = new ArrayList<>();
        for(EquipoEntidad equipo : almacen.obtenerCatalogoEquipo()){
            for(UnidadFisicaEntidad unidadFisica: almacen.obtenerUnidadesDeEquipo(equipo.getIdEquipo())){
                UnidadFisicaDTO dto = UnidadFisicaMapper.aDTO(unidadFisica);
                dto.setModelo(equipo.getModelo());
                todas.add(dto);
            }
        }
        return todas;
    }

    @Override
    public boolean cambiarEstado(Long idUnidad, String estado) {
        UnidadFisicaEntidad unidad = almacen.buscarUnidadPorId(idUnidad);
        if (unidad == null || estado == null) {
            return false;
        }
        for (int i = unidad.getOcupaciones().size() - 1; i >= 0; i--) {
            if ("Mantenimiento por daño".equals(unidad.getOcupaciones().get(i).getMotivoOcupacion())) {
                unidad.getOcupaciones().remove(i);
            }
        }
        unidad.setEstadoUnidad(estado);
        if (estado.startsWith("En mantenimiento")) {
            OcupacionUnidadEntidad m = new OcupacionUnidadEntidad();
            m.setFechaInicio(LocalDate.now());
            m.setFechaFin(LocalDate.now().plusYears(1));
            m.setMotivoOcupacion("Mantenimiento por daño");
            m.setEstadoOcupacion("En curso");
            unidad.getOcupaciones().add(m);
        }
        almacen.actualizarUnidad(unidad);
        return true;
    }
}
