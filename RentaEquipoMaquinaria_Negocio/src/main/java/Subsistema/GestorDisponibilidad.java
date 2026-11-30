/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Subsistema;

/**
 *
 * @author BALAMRUSH
 */
import BOs.IEquipoBO;
import BOs.IUnidadFisicaBO;
import Excepciones.NegocioException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import objetosdto.EquipoDTO;
import objetosdto.RequerimientoTecnicoDTO;
import objetosdto.UnidadFisicaDTO;
import objetosdto.PeriodoSolicitadoDTO;
import objetosdto.AccesorioDTO;
import objetosdto.OcupacionUnidadDTO;

public class GestorDisponibilidad {

    private IUnidadFisicaBO unidadFisicaBO;
    private IEquipoBO equipoBO;

    public GestorDisponibilidad(IEquipoBO equipoBO, IUnidadFisicaBO unidadFisicaBO) {
        this.equipoBO = equipoBO;
        this.unidadFisicaBO = unidadFisicaBO;
    }

    public List<EquipoDTO> buscarPorNombre(String nombreEquipo) {
        return equipoBO.buscarEquiposPorNombre(nombreEquipo);
    }

    public Map<EquipoDTO, String> buscarCompatibles(List<RequerimientoTecnicoDTO> requerimientos) {
        Map<EquipoDTO, String> evaluados = new LinkedHashMap<>();
        List<EquipoDTO> catalogo = equipoBO.buscarEquiposPorNombre("");
        if (catalogo == null) {
            return evaluados;
        }
        for (EquipoDTO equipo : catalogo) {
            if (equipo != null) {
                evaluados.put(equipo, motivoIncumplimiento(equipo, requerimientos));
            }
        }
        return evaluados;
    }

    private String motivoIncumplimiento(EquipoDTO equipo, List<RequerimientoTecnicoDTO> requerimientos) {
        List<String> motivos = new ArrayList<>();
        if (requerimientos == null) {
            return null;
        }
        for (RequerimientoTecnicoDTO requerimiento : requerimientos) {
            if (requerimiento == null) {
                continue;
            }
            String motivo = comparar(equipo, requerimiento);
            if (motivo != null) {
                motivos.add(motivo);
            }
        }
        return motivos.isEmpty() ? null : String.join(" · ", motivos);
    }

    private String comparar(EquipoDTO equipo, RequerimientoTecnicoDTO requerimiento) {
        Double solicitado = requerimiento.getValorRequerido();
        Double disponible = caracteristica(equipo, requerimiento.getCaracteristica());
        if (solicitado == null || disponible == null) {
            return null;
        }
        boolean minimo = "Mínimo".equalsIgnoreCase(requerimiento.getTipoLimite());
        if (minimo ? disponible >= solicitado : disponible <= solicitado) {
            return null;
        }
        String unidad = requerimiento.getUnidadMedida() == null ? "" : requerimiento.getUnidadMedida();
        String limite = minimo ? "mínimo" : "máximo";
        return nombreCaracteristica(requerimiento.getCaracteristica()) + " de " + numero(disponible) + " " + unidad
                + "; se piden " + numero(solicitado) + " " + unidad + " como " + limite;
    }

    private Double caracteristica(EquipoDTO equipo, String nombre) {
        if ("Profundidad de trabajo".equals(nombre)) {
            return equipo.getProfundidadExcavacion();
        }
        if ("Potencia mínima".equals(nombre)) {
            return equipo.getPotencia();
        }
        if ("Peso máximo permitido".equals(nombre)) {
            return equipo.getPeso();
        }
        if ("Ancho de acceso".equals(nombre)) {
            return equipo.getAnchoOperacion();
        }
        return null;
    }

    private String nombreCaracteristica(String nombre) {
        if ("Profundidad de trabajo".equals(nombre)) {
            return "profundidad";
        }
        if ("Potencia mínima".equals(nombre)) {
            return "potencia";
        }
        if ("Peso máximo permitido".equals(nombre)) {
            return "peso";
        }
        return "ancho";
    }

    private String numero(Double valor) {
        if (valor == Math.rint(valor)) {
            return String.valueOf(valor.longValue());
        }
        BigDecimal decimal = BigDecimal.valueOf(valor).stripTrailingZeros();
        return decimal.scale() < 2 ? decimal.setScale(2).toPlainString() : decimal.toPlainString();
    }

    public List<AccesorioDTO> accesoriosPropuestos(EquipoDTO equipo, List<AccesorioDTO> elegidos) {
        List<AccesorioDTO> propuestos = new ArrayList<>();
        if (equipo == null || equipo.getIdEquipo() == null) {
            return propuestos;
        }
        EquipoDTO actualizado = equipoBO.buscarEquipoPorId(equipo.getIdEquipo());
        List<AccesorioDTO> accesorios = actualizado == null ? equipo.getAccesorios() : actualizado.getAccesorios();
        if (accesorios == null) {
            return propuestos;
        }
        for (AccesorioDTO accesorio : accesorios) {
            if (accesorio != null && (Boolean.TRUE.equals(accesorio.getEsObligatorio()) || estaEn(accesorio, elegidos))) {
                propuestos.add(accesorio);
            }
        }
        return propuestos;
    }

    private boolean estaEn(AccesorioDTO accesorio, List<AccesorioDTO> elegidos) {
        if (elegidos == null) {
            return false;
        }
        for (AccesorioDTO elegido : elegidos) {
            if (elegido != null && Objects.equals(accesorio.getIdAccesorio(), elegido.getIdAccesorio())) {
                return true;
            }
        }
        return false;
    }

    public boolean estaDisponible(UnidadFisicaDTO unidad) {
        return unidad != null && unidad.getEstadoUnidad() != null
                && "Disponible".equalsIgnoreCase(unidad.getEstadoUnidad().trim());
    }

    public UnidadFisicaDTO ocupar(UnidadFisicaDTO unidad, PeriodoSolicitadoDTO periodo) throws NegocioException {
        if (unidad == null || unidad.getIdUnidad() == null || periodo == null
                || periodo.getFechaInicio() == null || periodo.getFechaFin() == null
                || periodo.getFechaFin().isBefore(periodo.getFechaInicio())) {
            throw new NegocioException("La unidad y un periodo válido son necesarios para registrarla como ocupada.");
        }
        UnidadFisicaDTO registrada = unidadFisicaBO.buscarPorId(unidad.getIdUnidad());
        if (registrada == null || unidadEnMantenimiento(registrada) || existeConflicto(registrada, periodo)) {
            throw new NegocioException("La unidad ya no está disponible para ese periodo.");
        }
        if (registrada.getOcupaciones() == null) {
            registrada.setOcupaciones(new ArrayList<>());
        }
        registrada.getOcupaciones().add(new OcupacionUnidadDTO(
                periodo.getFechaInicio(), periodo.getFechaFin(), "Renta", "Confirmada"));
        registrada.setEstadoUnidad("Ocupada");
        unidadFisicaBO.actualizar(registrada);
        return registrada;
    }

    public List<AccesorioDTO> listarAccesorios(EquipoDTO equipo) {
        if (equipo == null) {
            return new ArrayList<>();
        }

        return equipo.getAccesorios();
    }

    public List<UnidadFisicaDTO> unidadesLibres(EquipoDTO equipo, PeriodoSolicitadoDTO periodo) {

        if (equipo == null || periodo == null) {
            return new ArrayList<>();
        }

        List<UnidadFisicaDTO> unidades = unidadFisicaBO.obtenerUnidadesDeEquipo(equipo.getIdEquipo());

        List<UnidadFisicaDTO> disponibles = new ArrayList<>();

        for (UnidadFisicaDTO unidad : unidades) {
            if (!unidadEnMantenimiento(unidad) && !existeConflicto(unidad, periodo)) {
                disponibles.add(unidad);
            }
        }

        return disponibles;
    }

    public boolean unidadEnMantenimiento(UnidadFisicaDTO unidad) {

        if (unidad == null || unidad.getEstadoUnidad() == null) {
            return false;
        }

        return unidad.getEstadoUnidad().trim().equalsIgnoreCase("En mantenimiento");
    }

    public boolean existeConflicto(UnidadFisicaDTO unidad, PeriodoSolicitadoDTO periodo) {

        if (unidad == null || periodo == null || periodo.getFechaInicio() == null || periodo.getFechaFin() == null) {
            return true;
        }

        if (periodo.getFechaFin().isBefore(periodo.getFechaInicio())) {
            return true;
        }

        List<OcupacionUnidadDTO> ocupaciones = unidad.getOcupaciones();

        if (ocupaciones == null || ocupaciones.isEmpty()) {
            return false;
        }

        for (OcupacionUnidadDTO ocupacion : ocupaciones) {

            if (ocupacion == null || ocupacion.getFechaInicio() == null || ocupacion.getFechaFin() == null) {
                continue;
            }

            if (ocupacionCancelada(ocupacion)) {
                continue;
            }

            boolean seTraslapa = !ocupacion.getFechaFin().isBefore(periodo.getFechaInicio()) && !ocupacion.getFechaInicio().isAfter(periodo.getFechaFin());

            if (seTraslapa) {
                return true;
            }
        }

        return false;
    }

    private boolean ocupacionCancelada(OcupacionUnidadDTO ocupacion) {

        String estado = ocupacion.getEstadoOcupacion();

        if (estado == null) {
            return false;
        }

        estado = estado.trim();

        return estado.equalsIgnoreCase("Cancelada") || estado.equalsIgnoreCase("Cancelado") || estado.equalsIgnoreCase("Rechazada") || estado.equalsIgnoreCase("Rechazado");
    }
}
