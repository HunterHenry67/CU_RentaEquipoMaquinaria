/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DTO_negocio.OrdenEntregaDTO;

public interface IOrdenEntregaBO {

    OrdenEntregaDTO registrarOrden(Long idContratacion, OrdenEntregaDTO orden);

    OrdenEntregaDTO registrarOrdenRechazo(String folio, OrdenEntregaDTO orden);
}
