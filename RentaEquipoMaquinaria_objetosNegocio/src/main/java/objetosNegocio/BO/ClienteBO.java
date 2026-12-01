/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.BO;

import DAO.AlmacenTemporal;
import DAO.IAlmacenTemporal;
import DTO_negocio.ClienteDTO;
import java.util.List;
import objetosNegocio.mappers.ClienteMapper;

public class ClienteBO implements IClienteBO {

    private final IAlmacenTemporal almacen;

    public ClienteBO() {
        this.almacen = AlmacenTemporal.getInstance();
    }

    @Override
    public List<ClienteDTO> obtenerClientes() {
        return ClienteMapper.aDTOLista(almacen.obtenerClientes());
    }

    @Override
    public ClienteDTO buscarPorRFC(String rfc) {
        return ClienteMapper.aDTO(almacen.buscarClientePorRfc(rfc));
    }

    @Override
    public ClienteDTO registrar(ClienteDTO cliente) {
        return ClienteMapper.aDTO(almacen.registrarCliente(ClienteMapper.aEntidad(cliente)));
    }
}
