/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package BOs;

import java.util.List;
import objetosdto.ClienteDTO;

/**
 *
 * @author BALAMRUSH
 */
public interface IClienteBO {

    public abstract List<ClienteDTO> obtenerClientes();

    public abstract ClienteDTO buscarPorRFC(String rfc);

    public abstract ClienteDTO registrar(ClienteDTO cliente);
}
