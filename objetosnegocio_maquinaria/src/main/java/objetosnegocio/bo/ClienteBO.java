package objetosnegocio.bo;

import almacentemporal.AlmacenTemporal;
import java.util.ArrayList;
import java.util.List;
import objetosdto.ClienteDTO;
import Mappers.ClienteMapper;

/**
 * Los clientes. Por ahora se guardan en el almacén temporal, mientras no haya persistencia real.
 */
public class ClienteBO implements IClienteBO {

    private static ClienteBO instance;
    private final BOs.IClienteBO clienteBO = new BOs.ClienteBO(AlmacenTemporal.getInstance());

    private ClienteBO() {
    }

    public static ClienteBO getInstance() {
        if (instance == null) {
            instance = new ClienteBO();
        }
        return instance;
    }

    @Override
    public List<ClienteDTO> consultarClientes() {
        return new ArrayList<>(clienteBO.obtenerClientes());
    }

    @Override
    public List<ClienteDTO> buscarClientes(String filtro, String texto) {
        return new ArrayList<>(AlmacenTemporal.getInstance().buscarClientes(filtro, texto).stream().map(ClienteMapper::aDTO).toList());
    }

    @Override
    public ClienteDTO consultarPorRfc(String rfc) {
        return clienteBO.buscarPorRFC(rfc);
    }

    @Override
    public ClienteDTO guardarCliente(ClienteDTO cliente) {
        return clienteBO.registrar(cliente);
    }
}
