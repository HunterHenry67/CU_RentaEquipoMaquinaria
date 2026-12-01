/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DTO_negocio.ClienteDTO;
import java.util.List;

public interface IClienteBO {

    List<ClienteDTO> obtenerClientes();

    ClienteDTO buscarPorRFC(String rfc);

    ClienteDTO registrar(ClienteDTO cliente);
}
