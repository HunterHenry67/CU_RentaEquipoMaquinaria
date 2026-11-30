/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package presentacion;

import Infraestructura.CorreoServicio;
import Infraestructura.ICorreoServicio;
import Subsistema.AdminContratacionRenta;
import Subsistema.IAdminContratacionRenta;
import almacentemporal.AlmacenTemporal;
import almacentemporal.IAlmacenTemporal;
import java.util.Locale;
import javax.swing.UIManager;
import presentacion.control.ContratacionRenta;
import presentacion.control.CoordinadorAplicacion;
import presentacion.control.IContratacionRenta;
import subsistemaInicioSesion.SubsistemaInicioSesion;
import presentacion.vistas.AnalisisRequerimientoFrame;
import presentacion.vistas.BusquedaEquipoFrame;
import presentacion.vistas.CalendarioUnidadFrame;
import presentacion.vistas.CambiarPeriodoFrame;
import presentacion.vistas.CondicionesContratacionFrame;
import presentacion.vistas.CotizacionFrame;
import presentacion.vistas.EquiposCompatiblesFrame;
import presentacion.vistas.EvaluacionTecnicaFrame;
import presentacion.vistas.IdentificacionClienteFrame;
import presentacion.vistas.InicioSesionFrame;
import presentacion.vistas.MenuPrincipalFrame;
import presentacion.vistas.MotivoRechazoFrame;
import presentacion.vistas.OrdenEntregaFrame;
import presentacion.vistas.PropuestaPendienteFrame;
import presentacion.vistas.PropuestaRentaFrame;
import presentacion.vistas.RegistroClienteFrame;
import presentacion.vistas.RequisitosRentaFrame;
import presentacion.vistas.SeleccionAccesoriosFrame;
import presentacion.vistas.SinEquipoCompatibleFrame;
import presentacion.vistas.SolicitudDatosFaltantesFrame;
import presentacion.vistas.SolicitudRentaFrame;
import presentacion.vistas.UnidadMantenimientoFrame;
import presentacion.vistas.UnidadOcupadaFrame;
import presentacion.vistas.VerificacionCondicionFrame;
import presentacion.vistas.VerificacionInventarioFrame;

/**
 *
 * @author BALAMRUSH
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {     
            prepararAspecto();
            iniciar().abrirIniciarSesion();
        });
    }

    /**
     * El mismo aspecto en Windows y en Mac (con el de Mac los botones de color salen en blanco) y
     * el calendario y el selector de archivos en español.
     */
    public static void prepararAspecto() {
        Locale.setDefault(Locale.forLanguageTag("es-MX"));
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ex) {
            System.err.println("No se pudo cambiar el aspecto: " + ex.getMessage());
        }
    }

    /**
     * Arma la capa de presentación. El Control de Aplicación usa los subsistemas; cada ventana recibe el control para pedirle lo que necesite, y el Coordinador de
     * Aplicación recibe las ventanas para mostrarlas. El control le pide al coordinador cada cambio.
     */
    public static IContratacionRenta iniciar() {
        String apiKey = System.getenv("BREVO_API_KEY");
        String remitente = System.getenv("BREVO_SENDER_EMAIL");
        if (apiKey == null || apiKey.isBlank() || remitente == null || remitente.isBlank()) {
            return iniciar(correo -> false);
        }
        return iniciar(new CorreoServicio(apiKey.trim(), remitente.trim(), "Maquinaria"));
    }

    public static IContratacionRenta iniciar(ICorreoServicio correo) {
        IAlmacenTemporal almacen = new AlmacenTemporal();
        IAdminContratacionRenta subsistema = new AdminContratacionRenta(almacen);
        ContratacionRenta control = new ContratacionRenta(almacen, subsistema, new SubsistemaInicioSesion(), correo);
        CoordinadorAplicacion coordinador = new CoordinadorAplicacion(
                new InicioSesionFrame(control),
                new MenuPrincipalFrame(control),
                new IdentificacionClienteFrame(control),
                new RegistroClienteFrame(control),
                new BusquedaEquipoFrame(control),
                new SolicitudRentaFrame(control),
                new AnalisisRequerimientoFrame(control),
                new SolicitudDatosFaltantesFrame(control),
                new EquiposCompatiblesFrame(control),
                new SinEquipoCompatibleFrame(control),
                new SeleccionAccesoriosFrame(control),
                new EvaluacionTecnicaFrame(control),
                new CambiarPeriodoFrame(control),
                new VerificacionInventarioFrame(control),
                new UnidadMantenimientoFrame(control),
                new UnidadOcupadaFrame(control),
                new CalendarioUnidadFrame(control),
                new CondicionesContratacionFrame(control),
                new CotizacionFrame(control),
                new RequisitosRentaFrame(control),
                new PropuestaRentaFrame(control),
                new PropuestaPendienteFrame(control),
                new MotivoRechazoFrame(control),
                new VerificacionCondicionFrame(control),
                new OrdenEntregaFrame(control));
        control.setCoordinador(coordinador);
        return control;
    }

}
