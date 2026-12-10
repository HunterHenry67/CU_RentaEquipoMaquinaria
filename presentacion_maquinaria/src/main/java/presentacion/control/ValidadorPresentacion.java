package presentacion.control;

import java.time.LocalDate;
import java.util.List;
import DTO_negocio.ClienteDTO;
import DTO_negocio.ClienteEmpresaDTO;
import DTO_negocio.PeriodoSolicitadoDTO;
import DTO_negocio.RequerimientoTecnicoDTO;
import DTO_negocio.SolicitudRentaDTO;
import DTO_negocio.UsuarioDTO;

/**
 * Validaciones propias de la presentación: que lo capturado tenga un formato correcto.
 * Las usa el Control de Aplicación; no decide nada del negocio (si un cliente puede rentar,
 * si una unidad está libre, etc.).
 */
public class ValidadorPresentacion {

    private static final String CORREO = "^[\\w.-]+@([\\w-]+\\.)+[\\w-]{2,}$";
    private static final String RFC = "^[A-ZÑ&]{3,4}\\d{6}[A-Z0-9]{3}$";
    private static final String NUMERO = "^\\d+(\\.\\d+|,\\d{1,2})?$";
    
    private ValidadorPresentacion() {
    }

    public static boolean textoVacio(String texto) {
        return texto == null || texto.isBlank();
    }

    // Recibe pares de nombre y valor y regresa los nombres de los que vienen vacíos ("Nombre, RFC")
    public static String camposVacios(Object... nombreYValor) {
        StringBuilder faltan = new StringBuilder();
        for (int i = 0; i < nombreYValor.length; i += 2) {
            Object valor = nombreYValor[i + 1];
            if (valor == null || (valor instanceof String texto && textoVacio(texto))) {
                faltan.append(faltan.length() > 0 ? ", " : "").append(nombreYValor[i]);
            }
        }
        return faltan.toString();
    }

    public static String faltantesUsuario(UsuarioDTO usuario) {
        return camposVacios("Correo", usuario.getCorreo(), "Contraseña", usuario.getContrasenia());
    }

    public static String faltantesCliente(ClienteDTO cliente) {
        return camposVacios("Nombre", cliente.getNombre(), "Correo electrónico", cliente.getCorreo(),
                "Teléfono", cliente.getTelefono(), "RFC", cliente.getRfc());
    }

    public static String faltantesEncargado(ClienteEmpresaDTO empresa) {
        return camposVacios("Nombre del encargado", empresa.getNombreEncargadoEmpresa(),
                "Teléfono del encargado", empresa.getTelefonoEncargadoEmpresa(), "Puesto del encargado", empresa.getPuestoEncargadoEmpresa());
    }

    public static String faltantesSolicitud(SolicitudRentaDTO solicitud) {
        PeriodoSolicitadoDTO periodo = solicitud.getPeriodo();
        return camposVacios("Fecha de inicio", periodo == null ? null : periodo.getFechaInicio(),
                "Fecha final", periodo == null ? null : periodo.getFechaFin(),
                "Nombre de la obra", solicitud.getNombreObra(), "Dirección", solicitud.getDireccionObra(),
                "Actividad que va a realizar el cliente", solicitud.getDescripcionActividad());
    }

    public static boolean correoValido(String correo) {
        return correo != null && correo.trim().matches(CORREO);
    }

    public static boolean tieneLongitudMinima(String texto, int minimo) {
        return texto != null && texto.length() >= minimo;
    }

    public static boolean numeroEntero(String texto) {
        return texto != null && texto.trim().matches("^\\d+$");
    }

    public static boolean numeroValido(String texto) {
        return texto != null && texto.trim().matches(NUMERO);
    }

    public static boolean esNumeroConUnidad(String texto, String unidad) {
        if (texto == null) {
            return false;
        }
        return numeroValido(RequerimientosTecnicos.sinUnidad(texto, unidad));
    }

    public static boolean telefonoValido(String telefono) {
        return telefono != null && telefono.trim().matches("^\\d{10}$");
    }

    public static boolean rfcValido(String rfc) {
        return rfc != null && rfc.trim().toUpperCase().matches(RFC);
    }

    public static boolean fechaValida(LocalDate fecha) {
        return fecha != null;
    }

    // Las dos fechas capturadas y la final no antes de la inicial
    public static boolean esPeriodoValido(LocalDate inicio, LocalDate fin) {
        return fechaValida(inicio) && fechaValida(fin) && !fin.isBefore(inicio);
    }

    public static boolean seleccionValida(Object seleccion) {
        return seleccion != null;
    }

    // Registro de mantenimiento (CU-02)
    public static Boolean validarSeleccion(Long idUnidad) {
        return seleccionValida(idUnidad);
    }

    public static Boolean validarDatosMantenimiento(String tipoMantenimiento, LocalDate fechaRealizacion) {
        return !textoVacio(tipoMantenimiento) && fechaValida(fechaRealizacion);
    }

    public static Boolean validarDatosTrabajo(Long idDano, String trabajoRealizado, String resultado) {
        return idDano != null && !textoVacio(trabajoRealizado) && List.of("Atendido", "Pendiente").contains(resultado);
    }

    public static Boolean validarNuevoEstado(String nuevoEstado) {
        return List.of("Disponible", "En mantenimiento", "Fuera de servicio").contains(nuevoEstado);
    }

    /**
     * La primera característica con número (profundidad, potencia, peso, ancho) que se capturó sin un número
     * válido, o null si todas están bien.
     */
    public static String caracteristicaSinNumero(List<RequerimientoTecnicoDTO> lista) {
        for (String caracteristica : RequerimientosTecnicos.CARACTERISTICAS_NUMERICAS) {
            String texto = RequerimientosTecnicos.capturado(lista, caracteristica);
            if (texto != null && !esNumeroConUnidad(texto, RequerimientosTecnicos.unidad(caracteristica))) {
                return caracteristica;
            }
        }
        return null;
    }
}
