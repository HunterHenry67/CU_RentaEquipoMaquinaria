package admContratacionRenta;

import objetosNegocio.BO.IEquipoBO;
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
import DTO_negocio.AccesorioDTO;
import DTO_negocio.EquipoDTO;
import DTO_negocio.EvaluacionTecnicaDTO;
import DTO_negocio.RequerimientoTecnicoDTO;
import DTO_negocio.SolicitudRentaDTO;

/** Mantiene en memoria las evaluaciones técnicas hasta que el flujo las formaliza. */
class GestorEvaluacion {

    private static final String PREFIJO_TERRENO = "Tipo de terreno:";
    private final IEquipoBO equipoBO;
    private final Map<String, EvaluacionTemporal> evaluacionesTemporales = new LinkedHashMap<>();
    private final Set<String> foliosRegistrados = new HashSet<>();
    private List<RequerimientoTecnicoDTO> requerimientosActuales;
    private String folioActivo;

    public GestorEvaluacion(IEquipoBO equipoBO) {
        this.equipoBO = Objects.requireNonNull(equipoBO);
    }

    public void registrarSolicitud(SolicitudRentaDTO solicitud) throws NegocioException {
        if (solicitud == null || solicitud.getFolio() == null || solicitud.getFolio().isBlank()) {
            throw new NegocioException("La solicitud debe tener folio antes de iniciar la evaluación técnica.");
        }
        foliosRegistrados.add(solicitud.getFolio().trim().toUpperCase());
    }

    public Map<EquipoDTO, String> evaluarCatalogo(List<RequerimientoTecnicoDTO> requerimientos) throws NegocioException {
        Map<Criterio, Double> limites = validarRequerimientos(requerimientos);
        requerimientosActuales = copiarRequerimientos(requerimientos);

        List<EquipoDTO> catalogo = equipoBO.buscarEquiposPorNombre("");
        if (catalogo == null || catalogo.isEmpty()) {
            throw new NegocioException("No hay equipos registrados en el catálogo.");
        }

        Map<EquipoDTO, String> resultados = new LinkedHashMap<>();
        for (EquipoDTO equipo : catalogo) {
            if (equipo != null) {
                resultados.put(equipo, motivoIncumplimiento(equipo, limites));
            }
        }
        return resultados;
    }

    public List<EquipoDTO> buscarCompatibles(List<RequerimientoTecnicoDTO> requerimientos) throws NegocioException {
        return evaluarCatalogo(requerimientos).entrySet().stream()
                .filter(entrada -> entrada.getValue() == null)
                .map(Map.Entry::getKey)
                .toList();
    }

    public List<EquipoDTO> buscarPorRequerimiento(RequerimientoTecnicoDTO requerimiento) {
        if (requerimiento == null) {
            return List.of();
        }
        String nombre = nombreCaracteristica(requerimiento.getCaracteristica());
        Criterio criterio = Criterio.porNombre(nombre);
        Double valor = requerimiento.getValorRequerido();
        if (criterio == null || valor == null || !Double.isFinite(valor) || valor <= 0
                || !criterio.unidad.equalsIgnoreCase(requerimiento.getUnidadMedida())
                || !tipoLimite(criterio).equalsIgnoreCase(requerimiento.getTipoLimite())) {
            return List.of();
        }
        List<EquipoDTO> catalogo = equipoBO.buscarEquiposPorNombre("");
        if (catalogo == null) {
            return List.of();
        }
        return catalogo.stream()
                .filter(equipo -> equipo != null && cumpleRequerimiento(equipo, requerimiento))
                .toList();
    }

    public boolean agregarEquipo(String folio, EquipoDTO equipo, boolean esRecomendado) throws NegocioException {
        String clave = folioNormalizado(folio);
        EvaluacionTemporal temporal = evaluacionTemporal(clave);
        folioActivo = clave;

        if (equipo == null) {
            if (!esRecomendado) {
                temporal.evaluacion.setAlternativo(null);
                guardarTemporal(clave, temporal);
                return true;
            }
            return false;
        }

        EquipoDTO delCatalogo = equipo.getIdEquipo() == null ? null : equipoBO.buscarEquipoPorId(equipo.getIdEquipo());
        if (delCatalogo == null || !cumpleRequerimientos(delCatalogo, temporal.requerimientos)) {
            return false;
        }

        if (esRecomendado) {
            EquipoDTO anterior = temporal.evaluacion.getRecomendado();
            if (!Objects.equals(idEquipo(anterior), delCatalogo.getIdEquipo())) {
                temporal.evaluacion.setRecomendado(delCatalogo);
                if (Objects.equals(idEquipo(temporal.evaluacion.getAlternativo()), delCatalogo.getIdEquipo())) {
                    temporal.evaluacion.setAlternativo(null);
                }
            }
        } else {
            EquipoDTO recomendado = temporal.evaluacion.getRecomendado();
            if (recomendado == null || Objects.equals(recomendado.getIdEquipo(), delCatalogo.getIdEquipo())) {
                return false;
            }
            temporal.evaluacion.setAlternativo(delCatalogo);
        }

        temporal.evaluacion.setResultado("En evaluación");
        guardarTemporal(clave, temporal);
        return true;
    }

    public EvaluacionTecnicaDTO obtenerPorFolio(String folio) throws NegocioException {
        String clave = folioNormalizado(folio);
        folioActivo = clave;
        return obtenerEvaluacion(clave).evaluacion;
    }

    public List<EquipoDTO> obtenerAccesoriosDisponibles(String folio) throws NegocioException {
        EvaluacionTecnicaDTO evaluacion = obtenerEvaluacion(folioNormalizado(folio)).evaluacion;
        if (evaluacion.getRecomendado() == null) {
            throw new NegocioException("La evaluación no existe o no tiene equipo recomendado.");
        }

        List<EquipoDTO> equipos = new ArrayList<>();
        equipos.add(equipoDelCatalogo(evaluacion.getRecomendado()));
        if (evaluacion.getAlternativo() != null) {
            equipos.add(equipoDelCatalogo(evaluacion.getAlternativo()));
        }
        return equipos;
    }

    public List<AccesorioDTO> obtenerAccesoriosDisponiblesActuales() {
        if (folioActivo == null) {
            return List.of();
        }
        EvaluacionTemporal temporal = evaluacionesTemporales.get(folioActivo);
        if (temporal == null || temporal.evaluacion.getRecomendado() == null) {
            return List.of();
        }
        EquipoDTO recomendado = equipoBO.buscarEquipoPorId(temporal.evaluacion.getRecomendado().getIdEquipo());
        return recomendado == null || recomendado.getAccesorios() == null
                ? List.of() : new ArrayList<>(recomendado.getAccesorios());
    }

    public boolean agregarAccesorios(String folio, List<AccesorioDTO> accesorios) throws NegocioException {
        EvaluacionTecnicaDTO evaluacion = obtenerEvaluacion(folioNormalizado(folio)).evaluacion;
        EquipoDTO recomendado = evaluacion.getRecomendado();
        if (recomendado == null) {
            throw new NegocioException("La evaluación no existe o no tiene equipo recomendado.");
        }

        EquipoDTO catalogo = equipoDelCatalogo(recomendado);
        List<AccesorioDTO> confirmados = accesoriosConfirmados(catalogo, accesorios);
        if (confirmados == null) {
            return false;
        }
        recomendado.setAccesorios(confirmados);
        return true;
    }

    public boolean evaluacionValida(EvaluacionTecnicaDTO evaluacion) {
        return evaluacionValida(evaluacion, requerimientosActuales);
    }

    private boolean evaluacionValida(EvaluacionTecnicaDTO evaluacion, List<RequerimientoTecnicoDTO> requerimientos) {
        if (evaluacion == null || evaluacion.getRecomendado() == null || requerimientos == null) {
            return false;
        }
        if (!equipoCompatible(evaluacion.getRecomendado(), requerimientos)) {
            return false;
        }
        return evaluacion.getAlternativo() == null
                || (!Objects.equals(evaluacion.getRecomendado().getIdEquipo(), evaluacion.getAlternativo().getIdEquipo())
                && equipoCompatible(evaluacion.getAlternativo(), requerimientos));
    }

    public EvaluacionTecnicaDTO terminar(String folio) throws NegocioException {
        String clave = folioNormalizado(folio);
        EvaluacionTemporal temporal = obtenerEvaluacion(clave);
        EvaluacionTecnicaDTO evaluacion = temporal.evaluacion;
        if (!evaluacionValida(evaluacion, temporal.requerimientos)) {
            throw new NegocioException("La selección ya no cumple los requerimientos actuales.");
        }
        if (!incluyeObligatorios(evaluacion.getRecomendado(), evaluacion.getRecomendado().getAccesorios())) {
            throw new NegocioException("Revisa los accesorios obligatorios del equipo recomendado.");
        }

        evaluacion.setResultado("Cumple");
        evaluacion.setFechaEvaluacion(LocalDate.now());
        guardarTemporal(clave, temporal);
        folioActivo = clave;
        return evaluacion;
    }

    private EvaluacionTemporal evaluacionTemporal(String folio) throws NegocioException {
        validarSolicitudRegistrada(folio);
        EvaluacionTemporal temporal = evaluacionesTemporales.get(folio);
        if (temporal != null && !mismosRequerimientos(temporal.requerimientos, requerimientosActuales)) {
            temporal = null;
        }
        if (temporal == null) {
            if (requerimientosActuales == null || requerimientosActuales.isEmpty()) {
                throw new NegocioException("Primero captura y valida los requerimientos técnicos.");
            }
            temporal = new EvaluacionTemporal(copiarRequerimientos(requerimientosActuales), new EvaluacionTecnicaDTO());
        }
        return temporal;
    }

    private EvaluacionTemporal obtenerEvaluacion(String folio) throws NegocioException {
        validarSolicitudRegistrada(folio);
        EvaluacionTemporal temporal = evaluacionesTemporales.get(folio);
        if (temporal == null) {
            throw new NegocioException("La evaluación no existe para ese folio.");
        }
        return temporal;
    }

    private void guardarTemporal(String folio, EvaluacionTemporal temporal) {
        evaluacionesTemporales.put(folio, temporal);
    }

    private EquipoDTO equipoDelCatalogo(EquipoDTO seleccionado) throws NegocioException {
        EquipoDTO equipo = equipoBO.buscarEquipoPorId(seleccionado.getIdEquipo());
        if (equipo == null) {
            throw new NegocioException("El equipo seleccionado ya no aparece en el catálogo.");
        }
        return equipo;
    }

    private List<AccesorioDTO> accesoriosConfirmados(EquipoDTO equipo, List<AccesorioDTO> seleccion) {
        if (equipo == null || seleccion == null) {
            return null;
        }
        List<AccesorioDTO> disponibles = equipo.getAccesorios() == null ? List.of() : equipo.getAccesorios();
        Set<Long> ids = new HashSet<>();
        for (AccesorioDTO accesorio : seleccion) {
            if (accesorio == null || accesorio.getIdAccesorio() == null || !ids.add(accesorio.getIdAccesorio())) {
                return null;
            }
        }

        List<AccesorioDTO> confirmados = new ArrayList<>();
        for (AccesorioDTO disponible : disponibles) {
            if (ids.remove(disponible.getIdAccesorio())) {
                confirmados.add(disponible);
            } else if (Boolean.TRUE.equals(disponible.getEsObligatorio())) {
                return null;
            }
        }
        return ids.isEmpty() ? confirmados : null;
    }

    private boolean incluyeObligatorios(EquipoDTO equipo, List<AccesorioDTO> seleccion) {
        return accesoriosConfirmados(equipo, seleccion) != null;
    }

    private boolean equipoCompatible(EquipoDTO equipo, List<RequerimientoTecnicoDTO> requerimientos) {
        return cumpleRequerimientos(equipo, requerimientos);
    }

    private boolean evaluacionValidaEquipo(EquipoDTO equipo, List<RequerimientoTecnicoDTO> requerimientos) {
        try {
            Map<Criterio, Double> limites = validarRequerimientos(requerimientos);
            for (Map.Entry<Criterio, Double> entrada : limites.entrySet()) {
                Double valor = entrada.getKey().valorEquipo.apply(equipo);
                if (valor == null || !Double.isFinite(valor)
                        || (entrada.getKey().minimo ? valor < entrada.getValue() : valor > entrada.getValue())) {
                    return false;
                }
            }
            return true;
        } catch (NegocioException ex) {
            return false;
        }
    }

    private boolean cumpleRequerimientos(EquipoDTO equipo, List<RequerimientoTecnicoDTO> requerimientos) {
        return evaluacionValidaEquipo(equipo, requerimientos);
    }

    private boolean cumpleRequerimiento(EquipoDTO equipo, RequerimientoTecnicoDTO requerimiento) {
        Criterio criterio = Criterio.porNombre(nombreCaracteristica(requerimiento.getCaracteristica()));
        if (criterio == null) {
            return false;
        }
        Double real = criterio.valorEquipo.apply(equipo);
        Double limite = requerimiento.getValorRequerido();
        if (real == null) {
            return false;
        }
        return criterio.minimo ? real >= limite : real <= limite;
    }

    private String nombreCaracteristica(String nombre) {
        if (nombre == null) {
            return null;
        }
        int separador = nombre.indexOf(':');
        return (separador < 0 ? nombre : nombre.substring(0, separador)).trim();
    }

    private String tipoLimite(Criterio criterio) {
        return criterio.minimo ? "Mínimo" : "Máximo";
    }

    private String motivoIncumplimiento(EquipoDTO equipo, Map<Criterio, Double> limites) {
        List<String> motivos = new ArrayList<>();
        for (Map.Entry<Criterio, Double> entrada : limites.entrySet()) {
            Criterio criterio = entrada.getKey();
            Double valor = criterio.valorEquipo.apply(equipo);
            double limite = entrada.getValue();
            if (valor == null || !Double.isFinite(valor)) {
                motivos.add(criterio.nombre + ": sin dato en el catálogo");
            } else if (criterio.minimo ? valor < limite : valor > limite) {
                motivos.add(criterio.nombre + ": " + valor + " " + criterio.unidad
                        + " (" + (criterio.minimo ? "mínimo " : "máximo ") + limite + " " + criterio.unidad + ")");
            }
        }
        return motivos.isEmpty() ? null : String.join(", ", motivos);
    }

    private Map<Criterio, Double> validarRequerimientos(List<RequerimientoTecnicoDTO> requerimientos) throws NegocioException {
        if (requerimientos == null) {
            throw new NegocioException("Faltan requerimientos técnicos.");
        }
        Map<Criterio, Double> limites = new EnumMap<>(Criterio.class);
        boolean terrenoCapturado = false;
        for (RequerimientoTecnicoDTO requerimiento : requerimientos) {
            if (requerimiento == null || requerimiento.getCaracteristica() == null) {
                throw new NegocioException("Hay un requerimiento técnico incompleto.");
            }
            String caracteristica = requerimiento.getCaracteristica().trim();
            if (caracteristica.regionMatches(true, 0, PREFIJO_TERRENO, 0, PREFIJO_TERRENO.length())) {
                terrenoCapturado = !caracteristica.substring(PREFIJO_TERRENO.length()).isBlank();
                continue;
            }
            Criterio criterio = Criterio.porNombre(caracteristica);
            if (criterio == null) {
                continue;
            }
            Double valor = requerimiento.getValorRequerido();
            String limiteEsperado = criterio.minimo ? "Mínimo" : "Máximo";
            if (limites.containsKey(criterio) || valor == null || !Double.isFinite(valor) || valor <= 0
                    || !criterio.unidad.equalsIgnoreCase(requerimiento.getUnidadMedida())
                    || !limiteEsperado.equalsIgnoreCase(requerimiento.getTipoLimite())) {
                throw new NegocioException("Revisa el valor, la unidad y el límite de " + criterio.nombre + ".");
            }
            limites.put(criterio, valor);
        }
        if (limites.size() != Criterio.values().length) {
            throw new NegocioException("Faltan requerimientos técnicos.");
        }
        if (!terrenoCapturado) {
            throw new NegocioException("Falta capturar el tipo de terreno.");
        }
        return limites;
    }

    private List<RequerimientoTecnicoDTO> copiarRequerimientos(List<RequerimientoTecnicoDTO> requerimientos) {
        return requerimientos.stream()
                .map(requerimiento -> new RequerimientoTecnicoDTO(requerimiento.getCaracteristica(),
                        requerimiento.getValorRequerido(), requerimiento.getUnidadMedida(), requerimiento.getTipoLimite()))
                .toList();
    }

    private boolean mismosRequerimientos(List<RequerimientoTecnicoDTO> primero, List<RequerimientoTecnicoDTO> segundo) {
        return primero != null && segundo != null && primero.size() == segundo.size()
                && primero.stream().allMatch(a -> segundo.stream().anyMatch(b -> Objects.equals(a.getCaracteristica(), b.getCaracteristica())
                && Objects.equals(a.getValorRequerido(), b.getValorRequerido())
                && Objects.equals(a.getUnidadMedida(), b.getUnidadMedida())
                && Objects.equals(a.getTipoLimite(), b.getTipoLimite())));
    }

    private String folioNormalizado(String folio) throws NegocioException {
        if (folio == null || folio.isBlank()) {
            throw new NegocioException("El folio de la evaluación es obligatorio.");
        }
        return folio.trim().toUpperCase();
    }

    private void validarSolicitudRegistrada(String folio) throws NegocioException {
        if (!foliosRegistrados.contains(folio)) {
            throw new NegocioException("La solicitud no existe para ese folio.");
        }
    }

    private Long idEquipo(EquipoDTO equipo) {
        return equipo == null ? null : equipo.getIdEquipo();
    }

    private enum Criterio {
        PROFUNDIDAD("Profundidad de trabajo", "m", true, EquipoDTO::getProfundidadExcavacion),
        POTENCIA("Potencia mínima", "HP", true, EquipoDTO::getPotencia),
        PESO("Peso máximo permitido", "t", false, EquipoDTO::getPeso),
        ANCHO("Ancho de acceso", "m", false, EquipoDTO::getAnchoOperacion);

        private final String nombre;
        private final String unidad;
        private final boolean minimo;
        private final Function<EquipoDTO, Double> valorEquipo;

        Criterio(String nombre, String unidad, boolean minimo, Function<EquipoDTO, Double> valorEquipo) {
            this.nombre = nombre;
            this.unidad = unidad;
            this.minimo = minimo;
            this.valorEquipo = valorEquipo;
        }

        private static Criterio porNombre(String nombre) {
            for (Criterio criterio : values()) {
                if (criterio.nombre.equalsIgnoreCase(nombre)) {
                    return criterio;
                }
            }
            return null;
        }
    }

    private static final class EvaluacionTemporal {
        private final List<RequerimientoTecnicoDTO> requerimientos;
        private final EvaluacionTecnicaDTO evaluacion;

        private EvaluacionTemporal(List<RequerimientoTecnicoDTO> requerimientos, EvaluacionTecnicaDTO evaluacion) {
            this.requerimientos = requerimientos;
            this.evaluacion = evaluacion;
        }
    }
}
