/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package servicioCorreo;

import DTO_infraestructura.CorreoDTO;
/**
 *
 * @author BALAMRUSH
 */
public interface ICorreoServicio {
    public abstract boolean enviar(CorreoDTO correo);
}
