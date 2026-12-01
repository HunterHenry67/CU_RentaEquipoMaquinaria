/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DTO_negocio.ContratacionRentaDTO;

public interface IContratacionRentaBO {

    ContratacionRentaDTO registrarContratacion(ContratacionRentaDTO contratacion);

    boolean cancelarContratacion(Long idContratacion);
}
