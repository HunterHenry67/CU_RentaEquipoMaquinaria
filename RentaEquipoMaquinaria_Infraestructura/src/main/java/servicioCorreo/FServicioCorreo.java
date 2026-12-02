/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicioCorreo;

import DTO_infraestructura.CorreoDTO;


public class FServicioCorreo implements IServicioCorreo {

    private final ControlServicioCorreo control;

    public FServicioCorreo() {
        this.control = new ControlServicioCorreo();
    }

    @Override
    public boolean enviarCorreo(CorreoDTO correo) {
        return control.enviarCorreo(correo);
    }
}
