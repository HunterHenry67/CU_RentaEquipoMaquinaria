/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicioCorreo;

import DTO_infraestructura.CorreoDTO;

/**
 * Lo que la infraestructura de correo le ofrece al negocio.
 */
public interface IServicioCorreo {

    boolean enviarCorreo(CorreoDTO correo);
}
