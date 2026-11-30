package objetosnegocio.bo;

import almacentemporal.AlmacenTemporal;
import java.util.ArrayList;
import java.util.List;
import objetosdto.ClienteDTO;
import objetosnegocio.mappers.ClienteMapper;

/**
 * Los clientes. Por ahora se guardan en el almacén temporal, mientras no haya persistencia real.
 */
public class ClienteBO implements IClienteBO {

    private static ClienteBO instance;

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
        return new ArrayList<>(AlmacenTemporal.getInstance().obtenerClientes().stream().map(ClienteMapper::toDTO).toList());
    }

    @Override
    public List<ClienteDTO> buscarClientes(String filtro, String texto) {
        return new ArrayList<>(AlmacenTemporal.getInstance().buscarClientes(filtro, texto).stream().map(ClienteMapper::toDTO).toList());
    }

    @Override
    public ClienteDTO consultarPorRfc(String rfc) {
        return ClienteMapper.toDTO(AlmacenTemporal.getInstance().buscarClientePorRfc(rfc));
    }

    @Override
    public ClienteDTO guardarCliente(ClienteDTO cliente) {
        return ClienteMapper.toDTO(AlmacenTemporal.getInstance().registrarCliente(ClienteMapper.toEntity(cliente)));
    }

    @Override
    public void actualizarCliente(ClienteDTO cliente) {
        AlmacenTemporal.getInstance().actualizarCliente(ClienteMapper.toEntity(cliente));
    }
}
