package presentacion.control;

import DTO_negocio.DetalleDanioDTO;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.UIManager;
import DTO_negocio.EquipoDTO;
import DTO_negocio.ReporteDanioDTO;
import DTO_negocio.UnidadFisicaDTO;
import presentacion.mensajes.Mensaje;
import presentacion.vistas.BusquedaEquipoFrame;
import presentacion.vistas.BusquedaUnidadFrame;
import presentacion.vistas.InicioSesionFrame;
import presentacion.vistas.MenuPrincipalFrame;
import presentacion.vistas.RegistrarReporteDanioFrame;
import presentacion.vistas.RegistroDetalleDanioFrame;
import presentacion.vistas.Ventanas;


public class CoordinadorAplicacion implements ICoordinadorAplicacion {

    private final InicioSesionFrame inicioSesionFrame;
    private final MenuPrincipalFrame menuPrincipalFrame;  
    private final BusquedaEquipoFrame busquedaEquipoFrame;
    private final BusquedaUnidadFrame busquedaUnidadFrame;  
    private final RegistrarReporteDanioFrame reporteDanioFrame;
    private final RegistroDetalleDanioFrame detalleDanio;
    private final JFrame[] ventanas;

    public CoordinadorAplicacion(JFrame... ventanas) {
        this.ventanas = ventanas;
        UIManager.put("OptionPane.yesButtonText", "Sí");
        UIManager.put("OptionPane.noButtonText", "No");
        UIManager.put("OptionPane.okButtonText", "Aceptar");
        UIManager.put("OptionPane.cancelButtonText", "Cancelar");
        inicioSesionFrame = ventana(InicioSesionFrame.class);
        menuPrincipalFrame = ventana(MenuPrincipalFrame.class);  
        busquedaEquipoFrame = ventana(BusquedaEquipoFrame.class);
        busquedaUnidadFrame = ventana(BusquedaUnidadFrame.class);    
        reporteDanioFrame = ventana(RegistrarReporteDanioFrame.class);
        detalleDanio = ventana(RegistroDetalleDanioFrame.class);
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
    public void mostrarRegistroDetalleDanio() {      
        mostrar(detalleDanio);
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

    @Override
    public void mostrarBusquedaUnidad(List<UnidadFisicaDTO> unidades) {
        busquedaUnidadFrame.cargarUnidadesEnTabla(unidades);
        mostrar(busquedaUnidadFrame);
    }

    @Override
    public void mostrarRegistrarReporteDanio(ReporteDanioDTO reporte) {
        mostrar(reporteDanioFrame);
    }

    @Override
    public void mostrarBusquedaEquipo(List<EquipoDTO> catalogo) {
        busquedaEquipoFrame.mostrarEquipos(catalogo);
        mostrar(busquedaEquipoFrame);
    }
   
}
