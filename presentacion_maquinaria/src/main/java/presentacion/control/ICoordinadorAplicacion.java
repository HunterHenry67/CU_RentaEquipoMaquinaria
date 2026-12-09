package presentacion.control;

import java.util.List;
import DTO_negocio.EquipoDTO;
import DTO_negocio.ReporteDanioDTO;
import DTO_negocio.UnidadFisicaDTO;
import presentacion.mensajes.Mensaje;

/**
 * Coordinador de Aplicación: administra las ventanas. Muestra, oculta y actualiza cada pantalla
 * con los DTO que le da el Control de Aplicación. No valida, no consulta el almacén temporal y
 * no sabe nada del negocio.
 */
public interface ICoordinadorAplicacion {

    public abstract void mostrarInicioSesion();

    public abstract void mostrarMenuPrincipal();

    public abstract void mostrarBusquedaEquipo(List<EquipoDTO> catalogo);
    
    public abstract void mostrarRegistrarReporteDanio(ReporteDanioDTO reporte);
    
    public abstract void mostrarRegistroDetalleDanio();

    // Le pasa el mensaje a la ventana que se está viendo; los datos van en lugar de cada %s del texto
    public abstract void mostrarAviso(Mensaje mensaje, Object... datos);

    public abstract void mostrarMensaje(Mensaje mensaje, Object... datos);

    // Pregunta sí o no sobre la ventana visible; regresa true si el usuario dijo que sí
    public abstract boolean confirmar(Mensaje mensaje);
    
    public void mostrarBusquedaUnidad(List<UnidadFisicaDTO> unidades);
}
