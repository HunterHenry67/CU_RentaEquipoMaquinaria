package subsistemaRegistroMantenimiento;

/**
 * Error de una regla del registro de mantenimiento. La presentación lo muestra como aviso.
 */
public class NegocioException extends Exception {

    public NegocioException(String mensaje) {
        super(mensaje);
    }
}
