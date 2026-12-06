/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package presentacion.control;

import DTO_negocio.SolicitudRentaDTO;
import DTO_negocio.UnidadFisicaDTO;
import DTO_negocio.UsuarioDTO;

/**
 * @author Home
 */
public interface IContratacionRenta {


    public abstract void abrirIniciarSesion();

    public abstract void abrirMenuPrincipal();

    public abstract void abrirBusquedaEquipo();
    
    public abstract void abrirRegistroReporteDanio();
    
    public abstract void abrirRegistroDetalleDanio();

    public abstract void dejarOperacion();

    public abstract void pasarDatosUsuario(UsuarioDTO usuario);

    public abstract void buscarEquipos(String texto);   
}
