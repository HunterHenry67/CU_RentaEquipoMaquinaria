/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import dominio.ClienteEntidad;
import objetosNegocio.mappers.ClienteMapper;
import DAO.IAlmacenTemporal;
import java.util.ArrayList;
import java.util.List;
import DTO_negocio.ClienteDTO;

/**
 *
 * @author BALAMRUSH
 */
public class ClienteBO implements IClienteBO{

    private IAlmacenTemporal almacenTemporal;
    
    public ClienteBO(IAlmacenTemporal almacenTemporal){
        this.almacenTemporal = almacenTemporal;
    }
    
    @Override
    public List<ClienteDTO> obtenerClientes() {
        List<ClienteDTO> clientes = new ArrayList<>();
        for(ClienteEntidad entidad: almacenTemporal.obtenerClientes()){
            clientes.add(ClienteMapper.aDTO(entidad));
        }
        return clientes;
    }

    @Override
    public ClienteDTO buscarPorRFC(String rfc) {
        return ClienteMapper.aDTO(almacenTemporal.buscarClientePorRfc(rfc));
    }

    @Override
    public ClienteDTO registrar(ClienteDTO cliente) {
        ClienteEntidad entidad = ClienteMapper.aEntidad(cliente);
        return ClienteMapper.aDTO(almacenTemporal.registrarCliente(entidad));
    }
    
}
