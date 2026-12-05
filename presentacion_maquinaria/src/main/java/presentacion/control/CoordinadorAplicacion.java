package presentacion.control;

import java.util.List;
import javax.swing.JFrame;
import javax.swing.UIManager;
import DTO_negocio.EquipoDTO;
import presentacion.mensajes.Mensaje;
import presentacion.vistas.BusquedaEquipoFrame;
import presentacion.vistas.IdentificacionClienteFrame;
import presentacion.vistas.InicioSesionFrame;
import presentacion.vistas.MenuPrincipalFrame;
import presentacion.vistas.MotivoRechazoFrame;
import presentacion.vistas.RegistroClienteFrame;
import presentacion.vistas.Ventanas;


public class CoordinadorAplicacion implements ICoordinadorAplicacion {

    private final InicioSesionFrame inicioSesionFrame;
    private final MenuPrincipalFrame menuPrincipalFrame;
    private final IdentificacionClienteFrame identificacionClienteFrame;
    private final RegistroClienteFrame registroClienteFrame;
    private final BusquedaEquipoFrame busquedaEquipoFrame;   
    private final MotivoRechazoFrame motivoRechazoFrame;
    private final JFrame[] ventanas;

    public CoordinadorAplicacion(JFrame... ventanas) {
        this.ventanas = ventanas;
        UIManager.put("OptionPane.yesButtonText", "Sí");
        UIManager.put("OptionPane.noButtonText", "No");
        UIManager.put("OptionPane.okButtonText", "Aceptar");
        UIManager.put("OptionPane.cancelButtonText", "Cancelar");
        inicioSesionFrame = ventana(InicioSesionFrame.class);
        menuPrincipalFrame = ventana(MenuPrincipalFrame.class);
        identificacionClienteFrame = ventana(IdentificacionClienteFrame.class);
        registroClienteFrame = ventana(RegistroClienteFrame.class);
        busquedaEquipoFrame = ventana(BusquedaEquipoFrame.class);              
        motivoRechazoFrame = ventana(MotivoRechazoFrame.class);        
    }

    private <T extends JFrame> T ventana(Class<T> tipo) {
        for (JFrame v : ventanas) {
            if (tipo.isInstance(v)) {
                return tipo.cast(v);
            }
        }
        throw new IllegalArgumentException("Falta la ventana " + tipo.getSimpleName());
    }

    private void mostrar(JFrame ventana) {
        for (JFrame v : ventanas) {
            if (v != ventana) {
                v.setVisible(false);
            }
        }
        ventana.setVisible(true);
    }

    @Override
    public void mostrarInicioSesion() {
        inicioSesionFrame.limpiar();
        mostrar(inicioSesionFrame);
    }

    @Override
    public void mostrarMenuPrincipal() {
        menuPrincipalFrame.limpiar();
        mostrar(menuPrincipalFrame);
    }  

    @Override
    public void mostrarBusquedaEquipo(List<EquipoDTO> catalogo) {
        busquedaEquipoFrame.cargarEquiposEnTabla(catalogo);
        mostrar(busquedaEquipoFrame);
    }

    @Override
    public void mostrarAviso(Mensaje mensaje, Object... datos) {
        Ventanas.mostrarAviso(ventanaVisible(), mensaje.getTitulo(), mensaje.getTexto(datos));
    }

    @Override
    public void mostrarMensaje(Mensaje mensaje, Object... datos) {
        Ventanas.mostrarMensaje(ventanaVisible(), mensaje.getTitulo(), mensaje.getTexto(datos));
    }

    @Override
    public boolean confirmar(Mensaje mensaje) {
        return Ventanas.confirmar(ventanaVisible(), mensaje.getTitulo(), mensaje.getTexto());
    }

    private JFrame ventanaVisible() {
        for (JFrame v : ventanas) {
            if (v.isShowing()) {
                return v;
            }
        }
        return null;
    }
}
