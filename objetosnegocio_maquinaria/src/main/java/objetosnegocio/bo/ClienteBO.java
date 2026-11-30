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
        return new ArrayList<>(AlmacenTemporal.getInstance().obtenerClientes().stream().map(ClienteMapper::aDTO).toList());
    }

    @Override
    public List<ClienteDTO> buscarClientes(String filtro, String texto) {
        return new ArrayList<>(AlmacenTemporal.getInstance().buscarClientes(filtro, texto).stream().map(ClienteMapper::aDTO).toList());
    }

    @Override
    public ClienteDTO consultarPorRfc(String rfc) {
        return ClienteMapper.aDTO(AlmacenTemporal.getInstance().buscarClientePorRfc(rfc));
    }

    @Override
    public ClienteDTO guardarCliente(ClienteDTO cliente) {
        return ClienteMapper.aDTO(AlmacenTemporal.getInstance().registrarCliente(ClienteMapper.aEntidad(cliente)));
    }
}
