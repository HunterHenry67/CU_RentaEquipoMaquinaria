package presentacion.control;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import DTO_negocio.RequerimientoTecnicoDTO;

/** Convierte la captura de las pantallas en valores, unidades y límites técnicos. */
public final class RequerimientosTecnicos {

    public static final String PROFUNDIDAD = "Profundidad de trabajo";
    public static final String POTENCIA = "Potencia mínima";
    public static final String ALIMENTACION = "Tipo de alimentación";
    public static final String PESO = "Peso máximo permitido";
    public static final String TERRENO = "Tipo de terreno";
    public static final String ANCHO = "Ancho de acceso";
    private static final String MINIMO = "Mínimo";
    private static final String MAXIMO = "Máximo";
    static final List<String> CARACTERISTICAS_NUMERICAS = List.of(PROFUNDIDAD, POTENCIA, PESO, ANCHO);

    private RequerimientosTecnicos() {
    }

    // Unidad de cada característica con número
    static String unidad(String caracteristica) {
        switch (caracteristica) {
            case PROFUNDIDAD:
            case ANCHO:
                return "m";
            case POTENCIA:
                return "HP";
            case PESO:
                return "t";
            default:
                return null;
        }
    }

    /** Lo que se ve en el campo de esa característica ("120 HP"), o "" si no se ha capturado. */
    public static String texto(List<RequerimientoTecnicoDTO> lista, String caracteristica) {
        RequerimientoTecnicoDTO requerimiento = buscar(lista, caracteristica);
        if (requerimiento == null) {
            return "";
        }
        if (esDeTexto(caracteristica)) {
            String nombre = requerimiento.getCaracteristica();
            return nombre.length() > caracteristica.length() + 2 ? nombre.substring(caracteristica.length() + 2) : "";
        }
        return requerimiento.getValorRequerido() == null ? ""
                : formatoNumero(requerimiento.getValorRequerido()) + " " + requerimiento.getUnidadMedida();
    }

    /** El valor con número de esa característica, o null si no se ha capturado. */
    static Double valor(List<RequerimientoTecnicoDTO> lista, String caracteristica) {
        RequerimientoTecnicoDTO requerimiento = buscar(lista, caracteristica);
        return requerimiento == null ? null : requerimiento.getValorRequerido();
    }

    /**
     * Lo que escribió el asesor en el campo de esa característica, tal cual ("Potencia mínima: 120").
     * Lo usan las pantallas; el control lo revisa y lo convierte con convertir().
     */
    public static void capturar(List<RequerimientoTecnicoDTO> lista, String caracteristica, String textoCampo) {
        RequerimientoTecnicoDTO requerimiento = buscar(lista, caracteristica);
        String texto = textoCampo == null ? "" : textoCampo.trim();
        if (texto.isEmpty()) {
            if (requerimiento != null) {
                lista.remove(requerimiento);
            }
            return;
        }
        if (requerimiento == null) {
            requerimiento = new RequerimientoTecnicoDTO();
            lista.add(requerimiento);
        }
        requerimiento.setCaracteristica(caracteristica + ": " + texto);
        requerimiento.setValorRequerido(null);
        requerimiento.setUnidadMedida(null);
        requerimiento.setTipoLimite(null);
    }

    /** Lo que se capturó y todavía no se convierte ("120 HP"), o null si no hay nada pendiente. */
    static String capturado(List<RequerimientoTecnicoDTO> lista, String caracteristica) {
        return capturado(buscar(lista, caracteristica), caracteristica);
    }

    private static String capturado(RequerimientoTecnicoDTO requerimiento, String caracteristica) {
        if (requerimiento == null || requerimiento.getValorRequerido() != null) {
            return null;
        }
        String nombre = requerimiento.getCaracteristica();
        return nombre.length() > caracteristica.length() + 2 ? nombre.substring(caracteristica.length() + 2) : "";
    }

    // Otra lista con los mismos datos: la pantalla captura en ella sin tocar la que tiene el control
    public static List<RequerimientoTecnicoDTO> copia(List<RequerimientoTecnicoDTO> lista) {
        List<RequerimientoTecnicoDTO> copia = new ArrayList<>();
        if (lista != null) {
            for (RequerimientoTecnicoDTO r : lista) {
                copia.add(new RequerimientoTecnicoDTO(r.getCaracteristica(), r.getValorRequerido(), r.getUnidadMedida(), r.getTipoLimite()));
            }
        }
        return copia;
    }

    // Deja cada característica con número ya convertida; se llama después de validar lo capturado
    static void convertir(List<RequerimientoTecnicoDTO> lista) {
        for (String caracteristica : CARACTERISTICAS_NUMERICAS) {
            RequerimientoTecnicoDTO requerimiento = buscar(lista, caracteristica);
            String texto = capturado(requerimiento, caracteristica);
            if (texto == null) {
                continue;
            }
            String unidad = unidad(caracteristica);
            double valor = Double.parseDouble(sinUnidad(texto, unidad).replace(',', '.'));
            requerimiento.setCaracteristica(caracteristica);
            requerimiento.setValorRequerido(valor);
            requerimiento.setUnidadMedida(unidad);
            requerimiento.setTipoLimite(limite(caracteristica));
        }
    }

    private static String limite(String caracteristica) {
        return POTENCIA.equals(caracteristica) || PROFUNDIDAD.equals(caracteristica) ? MINIMO : MAXIMO;
    }

    private static boolean esDeTexto(String caracteristica) {
        return unidad(caracteristica) == null;
    }

    private static RequerimientoTecnicoDTO buscar(List<RequerimientoTecnicoDTO> lista, String caracteristica) {
        if (lista == null) {
            return null;
        }
        for (RequerimientoTecnicoDTO requerimiento : lista) {
            String nombre = requerimiento.getCaracteristica();
            if (nombre != null && (nombre.equals(caracteristica) || nombre.startsWith(caracteristica + ": "))) {
                return requerimiento;
            }
        }
        return null;
    }

    static String sinUnidad(String texto, String unidad) {
        String limpio = texto.trim();
        if (unidad == null) {
            return limpio;
        }
        int inicioUnidad = limpio.length() - unidad.length();
        return limpio.regionMatches(true, inicioUnidad, unidad, 0, unidad.length())
                ? limpio.substring(0, inicioUnidad).trim() : limpio;
    }

    private static String formatoNumero(Double valor) {
        if (valor == Math.rint(valor)) {
            return String.valueOf(valor.longValue());
        }
        BigDecimal numero = BigDecimal.valueOf(valor).stripTrailingZeros();
        return numero.scale() < 2 ? numero.setScale(2).toPlainString() : numero.toPlainString();
    }
}
