/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package admContratacionRenta;

import DTO_negocio.AccesorioDTO;
import DTO_negocio.EquipoDTO;
import DTO_negocio.EvaluacionTecnicaDTO;
import DTO_negocio.RequerimientoTecnicoDTO;
import Excepciones.NegocioException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import objetosNegocio.BO.IEquipoBO;
import objetosNegocio.BO.IEvaluacionTecnicaBO;

/**
 * La evaluación técnica de una solicitud: equipos que cumplen, recomendado, alternativa y accesorios.
 * Queda en la lista temporal hasta que se formaliza la contratación.
 */
class GestorEvaluacion {

    private static final String PREFIJO_TERRENO = "Tipo de terreno";

    private final IEvaluacionTecnicaBO evaluacionTecnicaBO;
    private final IEquipoBO equipoBO;
    private final List<EvaluacionTecnicaDTO> evaluacionesTemporales = new ArrayList<>();

    GestorEvaluacion(IEvaluacionTecnicaBO evaluacionTecnicaBO, IEquipoBO equipoBO) {
        this.evaluacionTecnicaBO = evaluacionTecnicaBO;
        this.equipoBO = equipoBO;
    }

    List<EquipoDTO> buscarCompatibles(List<RequerimientoTecnicoDTO> requerimientos) throws NegocioException {
        Map<Criterio, Double> limites = validarRequerimientos(requerimientos);
        List<EquipoDTO> compatibles = new ArrayList<>();
        for (EquipoDTO equipo : equipoBO.obtenerCatalogo()) {
            if (cumpleRequerimientos(equipo, limites)) {
                compatibles.add(equipo);
            }
        }
        return compatibles;
    }

    boolean agregarEquipo(String folio, EquipoDTO equipo, boolean esRecomendado) {
        EvaluacionTecnicaDTO evaluacion = obtenerEvaluacion(folio);
        if (evaluacion == null) {
            evaluacion = nuevaEvaluacion(folio);
        }
        if (!incluirEquipo(evaluacion, equipo, esRecomendado)) {
            return false;
        }
        return guardarTemporal(evaluacion);
    }

    EvaluacionTecnicaDTO obtenerPorFolio(String folio) throws NegocioException {
        EvaluacionTecnicaDTO evaluacion = obtenerEvaluacion(folio);
        if (evaluacion == null || evaluacion.getRecomendado() == null) {
            throw new NegocioException("La evaluación no existe o no tiene equipo recomendado");
        }
        return evaluacion;
    }

    boolean agregarAccesorios(String folio, List<AccesorioDTO> accesorios) throws NegocioException {
        EvaluacionTecnicaDTO evaluacion = obtenerPorFolio(folio);
        if (accesorios == null) {
            return false;
        }
        for (AccesorioDTO accesorio : accesorios) {
            if (!perteneceAlEquipo(accesorio, evaluacion.getRecomendado())) {
                return false;
            }
        }
        if (!incluyeObligatorios(accesorios, evaluacion.getRecomendado())) {
            return false;
        }
        incluirAccesorios(evaluacion, accesorios);
        return guardarTemporal(evaluacion);
    }

    // Regresa una copia: la evaluación temporal no se cambia desde afuera
    EvaluacionTecnicaDTO terminar(String folio) throws NegocioException {
        EvaluacionTecnicaDTO evaluacion = obtenerPorFolio(folio);
        marcarAceptada(evaluacion);
        guardarTemporal(evaluacion);
        return new EvaluacionTecnicaDTO(evaluacion.getFolioSolicitud(), evaluacion.getResultado(), evaluacion.getMotivoIncumplimiento(),
                evaluacion.getFechaEvaluacion(), copiar(evaluacion.getRecomendado()), copiar(evaluacion.getAlternativo()),
                new ArrayList<>(evaluacion.getAccesorios()));
    }

    boolean formalizar(String folio) {
        EvaluacionTecnicaDTO evaluacion = obtenerEvaluacion(folio);
        return evaluacion != null && evaluacionTecnicaBO.registrarEvaluacion(evaluacion) != null;
    }

    boolean descartarFormalizacion(String folio) {
        return evaluacionTecnicaBO.descartarEvaluacion(folio);
    }

    // ---------------------------------------------------------------- privados
    // Se piden las cuatro características con su unidad y su límite, y el tipo de terreno
    private Map<Criterio, Double> validarRequerimientos(List<RequerimientoTecnicoDTO> requerimientos) throws NegocioException {
        if (requerimientos == null) {
            throw new NegocioException("Faltan requerimientos técnicos");
        }
        Map<Criterio, Double> limites = new EnumMap<>(Criterio.class);
        boolean terrenoCapturado = false;
        for (RequerimientoTecnicoDTO requerimiento : requerimientos) {
            if (requerimiento == null || requerimiento.getCaracteristica() == null) {
                throw new NegocioException("Hay un requerimiento técnico incompleto");
            }
            String caracteristica = requerimiento.getCaracteristica().trim();
            if (caracteristica.regionMatches(true, 0, PREFIJO_TERRENO, 0, PREFIJO_TERRENO.length())) {
                terrenoCapturado = !caracteristica.substring(PREFIJO_TERRENO.length()).replace(":", "").isBlank();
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
                throw new NegocioException("Revisa el valor, la unidad y el límite de " + criterio.nombre);
            }
            limites.put(criterio, valor);
        }
        if (limites.size() != Criterio.values().length) {
            throw new NegocioException("Faltan requerimientos técnicos");
        }
        if (!terrenoCapturado) {
            throw new NegocioException("Falta capturar el tipo de terreno");
        }
        return limites;
    }

    // Lo que el catálogo no tiene registrado no cumple
    private boolean cumpleRequerimientos(EquipoDTO equipo, Map<Criterio, Double> limites) {
        for (Map.Entry<Criterio, Double> limite : limites.entrySet()) {
            Double valor = limite.getKey().valorEquipo.apply(equipo);
            if (valor == null || (limite.getKey().minimo ? valor < limite.getValue() : valor > limite.getValue())) {
                return false;
            }
        }
        return true;
    }

    private boolean perteneceAlEquipo(AccesorioDTO accesorio, EquipoDTO equipo) {
        return accesorio != null && contiene(accesoriosDe(equipo), accesorio);
    }

    private boolean incluyeObligatorios(List<AccesorioDTO> accesorios, EquipoDTO equipo) {
        for (AccesorioDTO delEquipo : accesoriosDe(equipo)) {
            if (Boolean.TRUE.equals(delEquipo.getEsObligatorio()) && !contiene(accesorios, delEquipo)) {
                return false;
            }
        }
        return true;
    }

    private EvaluacionTecnicaDTO obtenerEvaluacion(String folio) {
        if (folio == null) {
            return null;
        }
        for (EvaluacionTecnicaDTO evaluacion : evaluacionesTemporales) {
            if (evaluacion.getFolioSolicitud().equalsIgnoreCase(folio.trim())) {
                return evaluacion;
            }
        }
        return null;
    }

    private EvaluacionTecnicaDTO nuevaEvaluacion(String folio) {
        EvaluacionTecnicaDTO evaluacion = new EvaluacionTecnicaDTO();
        evaluacion.setFolioSolicitud(folio == null ? null : folio.trim().toUpperCase());
        evaluacion.setResultado("En evaluación");
        return evaluacion;
    }

    // El equipo se toma del catálogo para que traiga sus accesorios; la alternativa puede quedar vacía
    private boolean incluirEquipo(EvaluacionTecnicaDTO evaluacion, EquipoDTO equipo, boolean esRecomendado) {
        if (evaluacion.getFolioSolicitud() == null) {
            return false;
        }
        EquipoDTO delCatalogo = equipo == null ? null : equipoDelCatalogo(equipo.getIdEquipo());
        if (esRecomendado) {
            if (delCatalogo == null) {
                return false;
            }
            evaluacion.setRecomendado(delCatalogo);
            evaluacion.setAccesorios(new ArrayList<>());
            if (evaluacion.getAlternativo() != null && Objects.equals(evaluacion.getAlternativo().getIdEquipo(), delCatalogo.getIdEquipo())) {
                evaluacion.setAlternativo(null);
            }
            return true;
        }
        if (delCatalogo != null && evaluacion.getRecomendado() != null
                && Objects.equals(evaluacion.getRecomendado().getIdEquipo(), delCatalogo.getIdEquipo())) {
            return false;
        }
        evaluacion.setAlternativo(delCatalogo);
        return true;
    }

    private boolean incluirAccesorios(EvaluacionTecnicaDTO evaluacion, List<AccesorioDTO> accesorios) {
        List<AccesorioDTO> delEquipo = new ArrayList<>();
        for (AccesorioDTO accesorio : accesoriosDe(evaluacion.getRecomendado())) {
            if (contiene(accesorios, accesorio)) {
                delEquipo.add(accesorio);
            }
        }
        evaluacion.setAccesorios(delEquipo);
        return true;
    }

    private boolean marcarAceptada(EvaluacionTecnicaDTO evaluacion) {
        evaluacion.setResultado("Aceptada");
        evaluacion.setFechaEvaluacion(LocalDate.now());
        return true;
    }

    private boolean guardarTemporal(EvaluacionTecnicaDTO evaluacion) {
        EvaluacionTecnicaDTO anterior = obtenerEvaluacion(evaluacion.getFolioSolicitud());
        if (anterior != null) {
            evaluacionesTemporales.remove(anterior);
        }
        return evaluacionesTemporales.add(evaluacion);
    }

    private EquipoDTO copiar(EquipoDTO equipo) {
        if (equipo == null) {
            return null;
        }
        return new EquipoDTO(equipo.getIdEquipo(), equipo.getMarca(), equipo.getModelo(), equipo.getPotencia(), equipo.getPeso(),
                equipo.getAnchoOperacion(), equipo.getProfundidadExcavacion(), equipo.getCostoDiario(),
                new ArrayList<>(accesoriosDe(equipo)), equipo.getDepositoGarantia());
    }

    private EquipoDTO equipoDelCatalogo(Long idEquipo) {
        for (EquipoDTO equipo : equipoBO.obtenerCatalogo()) {
            if (Objects.equals(equipo.getIdEquipo(), idEquipo)) {
                return equipo;
            }
        }
        return null;
    }

    private List<AccesorioDTO> accesoriosDe(EquipoDTO equipo) {
        return equipo == null || equipo.getAccesorios() == null ? new ArrayList<>() : equipo.getAccesorios();
    }

    private boolean contiene(List<AccesorioDTO> lista, AccesorioDTO buscado) {
        if (lista == null || buscado == null) {
            return false;
        }
        for (AccesorioDTO accesorio : lista) {
            if (accesorio != null && Objects.equals(accesorio.getIdAccesorio(), buscado.getIdAccesorio())) {
                return true;
            }
        }
        return false;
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
            String buscado = nombre == null ? "" : (nombre.contains(":") ? nombre.substring(0, nombre.indexOf(':')) : nombre).trim();
            for (Criterio criterio : values()) {
                if (criterio.nombre.equalsIgnoreCase(buscado)) {
                    return criterio;
                }
            }
            return null;
        }
    }
}
