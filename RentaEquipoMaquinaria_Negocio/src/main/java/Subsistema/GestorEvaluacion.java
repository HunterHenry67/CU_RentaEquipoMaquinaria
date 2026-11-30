package Subsistema;

import Mappers.EquipoMapper;
import Excepciones.NegocioException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import objetosdto.AccesorioDTO;
import objetosdto.EquipoDTO;
import objetosdto.EquipoSolicitadoDTO;
import objetosdto.EvaluacionTecnicaDTO;
import objetosdto.RequerimientoTecnicoDTO;
import objetosdto.SolicitudRentaDTO;

/** Evaluación temporal del equipo solicitado. La disponibilidad de unidades se revisa en F3. */
public class GestorEvaluacion implements IEvaluacionTecnica {
    private final List<EquipoDTO> catalogo;
    private static final String TERRENO = "Tipo de terreno:";
    private final SolicitudRentaDTO solicitud;

    public GestorEvaluacion(List<EquipoDTO> catalogo, SolicitudRentaDTO solicitud) {
        this.catalogo = catalogo.stream().map(GestorEvaluacion::copiar).toList();
        this.solicitud = Objects.requireNonNull(solicitud);
    }

    private enum Criterio {
        PROFUNDIDAD("Profundidad de trabajo", "m", true, EquipoDTO::getProfundidadExcavacion),
        POTENCIA("Potencia mínima", "HP", true, EquipoDTO::getPotencia),
        PESO("Peso máximo permitido", "t", false, EquipoDTO::getPeso),
        ANCHO("Ancho de acceso", "m", false, EquipoDTO::getAnchoOperacion);

        final String nombre;
        final String unidad;
        final boolean minimo;
        final Function<EquipoDTO, Double> especificacion;

        Criterio(String nombre, String unidad, boolean minimo, Function<EquipoDTO, Double> especificacion) {
            this.nombre = nombre;
            this.unidad = unidad;
            this.minimo = minimo;
            this.especificacion = especificacion;
        }

        double valor(List<RequerimientoTecnicoDTO> lista) throws NegocioException {
            Double valor = null;
            for (RequerimientoTecnicoDTO dato : lista) {
                if (dato == null) throw new NegocioException("Hay un requerimiento sin capturar.");
                if (!nombre.equals(dato.getCaracteristica())) continue;
                Double capturado = dato.getValorRequerido();
                if (valor != null || capturado == null || !Double.isFinite(capturado) || capturado <= 0
                        || !unidad.equalsIgnoreCase(dato.getUnidadMedida())
                        || !(minimo ? "Mínimo" : "Máximo").equalsIgnoreCase(dato.getTipoLimite())) {
                    throw new NegocioException("Revisa el valor, la unidad y el límite de " + nombre + ".");
                }
                valor = capturado;
            }
            if (valor == null) throw new NegocioException("Falta capturar " + nombre + ".");
            return valor;
        }
    }

    private static Map<Criterio, Double> limites(List<RequerimientoTecnicoDTO> requerimientos) throws NegocioException {
        if (requerimientos == null) throw new NegocioException("Faltan los requerimientos técnicos.");
        var limites = new EnumMap<Criterio, Double>(Criterio.class);
        for (Criterio criterio : Criterio.values()) limites.put(criterio, criterio.valor(requerimientos));
        if (requerimientos.stream().map(RequerimientoTecnicoDTO::getCaracteristica)
                .noneMatch(texto -> texto != null && texto.startsWith(TERRENO) && !texto.substring(TERRENO.length()).isBlank())) {
            throw new NegocioException("Falta capturar el tipo de terreno.");
        }

        return limites;
    }

    public void validarCaptura() throws NegocioException {
        pedido(solicitud.getFolio());
        limites(solicitud.getRequerimientos());
    }

    public static Map<EquipoDTO, String> compararCatalogo(List<EquipoDTO> catalogo,
            List<RequerimientoTecnicoDTO> requerimientos) throws NegocioException {
        var limites = limites(requerimientos);
        Map<EquipoDTO, String> comparacion = new LinkedHashMap<>();
        for (EquipoDTO equipo : catalogo) {
            List<String> motivos = new ArrayList<>();
            for (var dato : limites.entrySet()) {
                Criterio criterio = dato.getKey();
                Double real = criterio.especificacion.apply(equipo);
                double limite = dato.getValue();
                // El catálogo sólo descarta el equipo cuando tiene un dato que contradice el requisito.
                if (real != null && (criterio.minimo ? real < limite : real > limite)) {
                    motivos.add(criterio.nombre + ": " + real + " " + criterio.unidad + " ("
                            + (criterio.minimo ? "mínimo " : "máximo ") + limite + " " + criterio.unidad + ")");
                }
            }
            comparacion.put(copiar(equipo), motivos.isEmpty() ? null : String.join(", ", motivos));
        }
        return comparacion;
    }

    @Override
    public List<EquipoDTO> buscarEquipoCompatibles(List<RequerimientoTecnicoDTO> requerimientos) throws NegocioException {
        return compararCatalogo(catalogo, requerimientos).entrySet().stream()
                .filter(entrada -> entrada.getValue() == null).map(Map.Entry::getKey).toList();
    }

    private EquipoSolicitadoDTO pedido(String folio) throws NegocioException {
        if (folio == null || folio.isBlank() || !folio.trim().equalsIgnoreCase(solicitud.getFolio())) {
            throw new NegocioException("No existe una evaluación para ese folio.");
        }
        String estado = solicitud.getEstadoSolicitud();
        if ("Cancelada".equalsIgnoreCase(estado) || "Formalizada".equalsIgnoreCase(estado)
                || "Rechazada".equalsIgnoreCase(estado) || "Sin solución técnica".equalsIgnoreCase(estado)) {
            throw new NegocioException("La solicitud ya está cerrada.");
        }
        if (solicitud.getEquiposSolicitados() == null || solicitud.getEquiposSolicitados().isEmpty()
                || solicitud.getEquiposSolicitados().get(0) == null) {
            throw new NegocioException("Falta el equipo solicitado por el cliente.");
        }
        return solicitud.getEquiposSolicitados().get(0);
    }

    private EvaluacionTecnicaDTO conRecomendado(String folio) throws NegocioException {
        EvaluacionTecnicaDTO evaluacion = pedido(folio).getEvaluacion();
        if (evaluacion == null || evaluacion.getRecomendado() == null) throw new NegocioException("Primero elige el equipo recomendado.");
        return evaluacion;
    }

    @Override
    public boolean agregarEquipoEvaluacion(String folio, EquipoDTO equipo, boolean esRecomendado) throws NegocioException {
        EquipoSolicitadoDTO pedido = pedido(folio);
        var evaluacion = pedido.getEvaluacion();
        if (!esRecomendado) evaluacion = conRecomendado(folio);
        if (equipo == null && !esRecomendado) {
            evaluacion.setAlternativo(null);
            return true;
        }
        var compatibles = buscarEquipoCompatibles(solicitud.getRequerimientos());
        EquipoDTO elegido = compatibles.stream().filter(e -> equipo != null && Objects.equals(e.getIdEquipo(), equipo.getIdEquipo()))
                .findFirst().orElse(null);
        if (elegido == null) return false;
        if (evaluacion == null) evaluacion = new EvaluacionTecnicaDTO();
        if (!esRecomendado && Objects.equals(elegido.getIdEquipo(), evaluacion.getRecomendado().getIdEquipo())) return false;
        if (esRecomendado) {
            if (evaluacion.getRecomendado() == null || !Objects.equals(evaluacion.getRecomendado().getIdEquipo(), elegido.getIdEquipo())) {
                elegido.setAccesorios(new ArrayList<>());
                evaluacion.setRecomendado(elegido);
                if (evaluacion.getAlternativo() != null && Objects.equals(elegido.getIdEquipo(), evaluacion.getAlternativo().getIdEquipo())) {
                    evaluacion.setAlternativo(null);
                }
            }
        } else {
            elegido.setAccesorios(new ArrayList<>());
            evaluacion.setAlternativo(elegido);
        }
        evaluacion.setResultado("En evaluación");
        pedido.setEvaluacion(evaluacion);
        return true;
    }

    private static EquipoDTO copiar(EquipoDTO equipo) {
        return EquipoMapper.aDTO(EquipoMapper.aEntidad(equipo));
    }

    private EquipoDTO delCatalogo(EquipoDTO equipo) throws NegocioException {
        EquipoDTO actual = catalogo.stream().filter(e -> Objects.equals(e.getIdEquipo(), equipo.getIdEquipo()))
                .findFirst().orElse(null);
        if (actual == null) throw new NegocioException("El equipo ya no está en el catálogo.");
        return copiar(actual);
    }

    @Override
    public List<EquipoDTO> obtenerAccesoriosDisponibles(String folio) throws NegocioException {
        var evaluacion = conRecomendado(folio);
        List<EquipoDTO> opciones = new ArrayList<>();
        opciones.add(delCatalogo(evaluacion.getRecomendado()));
        if (evaluacion.getAlternativo() != null) opciones.add(delCatalogo(evaluacion.getAlternativo()));
        return opciones;
    }

    private List<AccesorioDTO> seleccionValida(EquipoDTO modelo, List<AccesorioDTO> seleccion) {
        if (seleccion == null) return null;
        Set<Long> ids = new HashSet<>();
        for (AccesorioDTO accesorio : seleccion) {
            if (accesorio == null || accesorio.getIdAccesorio() == null || !ids.add(accesorio.getIdAccesorio())) return null;
        }
        List<AccesorioDTO> confirmados = new ArrayList<>();
        for (AccesorioDTO disponible : modelo.getAccesorios()) {
            if (ids.remove(disponible.getIdAccesorio())) confirmados.add(disponible);
            else if (Boolean.TRUE.equals(disponible.getEsObligatorio())) return null;
        }
        return ids.isEmpty() ? confirmados : null;
    }

    @Override
    public boolean registrarSeleccionAccesorios(String folio, List<AccesorioDTO> seleccion) throws NegocioException {
        EquipoDTO recomendado = conRecomendado(folio).getRecomendado();
        List<AccesorioDTO> confirmados = seleccionValida(delCatalogo(recomendado), seleccion);
        if (confirmados == null) return false;
        recomendado.setAccesorios(confirmados);
        return true;
    }

    @Override
    public EvaluacionTecnicaDTO terminarEvaluacion(String folio) throws NegocioException {
        var evaluacion = conRecomendado(folio);
        var compatibles = buscarEquipoCompatibles(solicitud.getRequerimientos()).stream().map(EquipoDTO::getIdEquipo).toList();
        if (!compatibles.contains(evaluacion.getRecomendado().getIdEquipo()) || (evaluacion.getAlternativo() != null
                && !compatibles.contains(evaluacion.getAlternativo().getIdEquipo()))) {
            throw new NegocioException("La selección ya no cumple los requerimientos actuales.");
        }
        if (!registrarSeleccionAccesorios(folio, evaluacion.getRecomendado().getAccesorios())) {
            throw new NegocioException("Revisa los accesorios obligatorios del recomendado.");
        }
        if (!"Cumple".equals(evaluacion.getResultado()) || evaluacion.getFechaEvaluacion() == null) {
            evaluacion.setFechaEvaluacion(LocalDate.now());
        }
        evaluacion.setResultado("Cumple");
        solicitud.setEstadoSolicitud("Evaluada");
        return evaluacion;
    }
}
