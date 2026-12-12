/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.EquipoDTO;
import DTO_negocio.PeriodoSolicitadoDTO;
import DTO_negocio.UnidadFisicaDTO;
import dominio.OcupacionUnidadEntidad;
import dominio.UnidadFisicaEntidad;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import objetosNegocio.mappers.EquipoMapper;
import objetosNegocio.mappers.UnidadFisicaMapper;

public class UnidadFisicaBO implements IUnidadFisicaBO {

    private static UnidadFisicaBO instance;
    private final IAlmacenTemporal almacen;

    private UnidadFisicaBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    public static IUnidadFisicaBO getInstance() {
        if (instance == null) {
            instance = new UnidadFisicaBO();
        }
        return instance;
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

    @Override
    public List<UnidadFisicaDTO> buscarUnidades(List<EquipoDTO> equipos, String estado) {
        Set<Long> idsEquipo = new HashSet<>();
        for (EquipoDTO equipo : equipos) {
            idsEquipo.add(equipo.getIdEquipo());
        }
        List<UnidadFisicaDTO> encontradas = new ArrayList<>();
        for (UnidadFisicaEntidad unidad : almacen.consultarUnidades()) {
            boolean delEquipo = idsEquipo.contains(almacen.buscarEquipoDeUnidad(unidad.getIdUnidad()).getIdEquipo());
            UnidadFisicaDTO dto = conEstadoDeHoy(unidad);
            boolean delEstado = estado == null || estado.isBlank() || estado.equals(dto.getEstadoUnidad());
            if (delEquipo && delEstado) {
                encontradas.add(dto);
            }
        }
        return encontradas;
    }

    @Override
    public UnidadFisicaDTO obtenerUnidad(Long idUnidad) {
        UnidadFisicaEntidad unidad = almacen.buscarUnidadPorId(idUnidad);
        if (unidad == null) {
            throw new IllegalArgumentException("No existe la unidad " + idUnidad + ".");
        }
        return conEstadoDeHoy(unidad);
    }

    @Override
    public UnidadFisicaDTO actualizarEstado(Long idUnidad, String nuevoEstado) {
        UnidadFisicaEntidad unidad = almacen.buscarUnidadPorId(idUnidad);
        if (unidad == null) {
            throw new IllegalArgumentException("No existe la unidad " + idUnidad + ".");
        }
        unidad.setEstadoUnidad(nuevoEstado);
        almacen.actualizarUnidad(unidad);
        return conEquipo(unidad);
    }

    // La entidad no guarda su equipo: se lo pide al almacén
    private UnidadFisicaDTO conEquipo(UnidadFisicaEntidad unidad) {
        UnidadFisicaDTO dto = UnidadFisicaMapper.aDTO(unidad);
        dto.setEquipo(EquipoMapper.aDTO(almacen.buscarEquipoDeUnidad(unidad.getIdUnidad())));
        return dto;
    }

    // Ocupada solo si hoy tiene una ocupación; una renta que ya terminó no la deja ocupada
    private UnidadFisicaDTO conEstadoDeHoy(UnidadFisicaEntidad unidad) {
        UnidadFisicaDTO dto = conEquipo(unidad);
        LocalDate hoy = LocalDate.now();
        boolean ocupadaHoy = false;
        for (OcupacionUnidadEntidad ocupacion : unidad.getOcupaciones()) {
            if (cruza(ocupacion.getFechaInicio(), ocupacion.getFechaFin(), hoy, hoy)) {
                ocupadaHoy = true;
            }
        }
        if (ocupadaHoy) {
            dto.setEstadoUnidad("Ocupada");
        } else if ("Ocupada".equals(unidad.getEstadoUnidad())) {
            dto.setEstadoUnidad("Disponible");
        }
        return dto;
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
}
