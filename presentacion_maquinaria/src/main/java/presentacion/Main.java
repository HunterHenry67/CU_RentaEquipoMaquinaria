/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package presentacion;

import admContratacionRenta.AdminContratacionRenta;
import admContratacionRenta.IAdminContratacionRenta;
import java.util.Locale;
import javax.swing.UIManager;
import presentacion.control.ContratacionRenta;
import presentacion.control.CoordinadorAplicacion;
import presentacion.control.IContratacionRenta;
import subsistemaInicioSesion.SubsistemaInicioSesion;
import presentacion.vistas.BusquedaEquipoFrame;
import presentacion.vistas.IdentificacionClienteFrame;
import presentacion.vistas.InicioSesionFrame;
import presentacion.vistas.MenuPrincipalFrame;
import presentacion.vistas.MotivoRechazoFrame;
import presentacion.vistas.RegistroClienteFrame;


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

   
    public static void prepararAspecto() {
        Locale.setDefault(Locale.forLanguageTag("es-MX"));
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ex) {
            System.err.println("No se pudo cambiar el aspecto: " + ex.getMessage());
        }
    }
    public static IContratacionRenta iniciar() {
        IAdminContratacionRenta subsistema = new AdminContratacionRenta();
        ContratacionRenta control = new ContratacionRenta(subsistema, new SubsistemaInicioSesion());
        CoordinadorAplicacion coordinador = new CoordinadorAplicacion(
                new InicioSesionFrame(control),
                new MenuPrincipalFrame(control),
                new IdentificacionClienteFrame(control),
                new RegistroClienteFrame(control),
                new BusquedaEquipoFrame(control),             
                new MotivoRechazoFrame(control));         
        control.setCoordinador(coordinador);
        return control;
    }

}
