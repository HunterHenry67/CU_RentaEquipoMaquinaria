/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package admContratacionRenta;

import DTO_negocio.ClienteDTO;
import DTO_negocio.ClienteEmpresaDTO;
import Excepciones.NegocioException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import objetosNegocio.BO.IClienteBO;

/**
 * Búsqueda y registro de clientes.
 */
class GestorClientes {

    private static final String CORREO = "^[\\w.-]+@([\\w-]+\\.)+[\\w-]{2,}$";
    private static final String RFC = "^[A-ZÑ&]{3,4}\\d{6}[A-Z0-9]{3}$";
    private static final String TELEFONO = "^\\d{10}$";

    private final IClienteBO clienteBO;

    GestorClientes(IClienteBO clienteBO) {
        this.clienteBO = clienteBO;
    }

    List<ClienteDTO> buscarPorFiltro(String rfc, String nombre, String tipo, String telefono) {
        List<ClienteDTO> filtrados = new ArrayList<>();
        for (ClienteDTO cliente : clienteBO.obtenerClientes()) {
            if (coincide(cliente.getRfc(), rfc) && coincide(cliente.getNombre(), nombre)
                    && coincide(cliente.getTipoCliente(), tipo) && coincide(cliente.getTelefono(), telefono)) {
                filtrados.add(cliente);
            }
        }
        return filtrados;
    }

    ClienteDTO registrar(ClienteDTO cliente) throws NegocioException {
        if (cliente == null) {
            throw new NegocioException("Faltan los datos del cliente.");
        }
        if (textoVacio(cliente.getNombre())) {
            throw new NegocioException("El nombre del cliente es obligatorio.");
        }
        if (clienteBO.buscarPorRFC(cliente.getRfc()) != null) {
            throw new NegocioException("El cliente con el RFC ingresado ya existe.");
        }
        if (!correoValido(cliente.getCorreo())) {
            throw new NegocioException("El correo del cliente no es válido.");
        }
        if (!telefonoValido(cliente.getTelefono())) {
            throw new NegocioException("El teléfono debe tener 10 dígitos.");
        }
        if (!rfcValido(cliente.getRfc())) {
            throw new NegocioException("El RFC no es válido.");
        }
        if (cliente instanceof ClienteEmpresaDTO empresa) {
            if (textoVacio(empresa.getNombreEncargadoEmpresa()) || textoVacio(empresa.getPuestoEncargadoEmpresa())) {
                throw new NegocioException("El nombre y el puesto del encargado de la empresa son obligatorios.");
            }
            if (!telefonoValido(empresa.getTelefonoEncargadoEmpresa())) {
                throw new NegocioException("El teléfono del encargado debe tener 10 dígitos.");
            }
            if (textoVacio(empresa.getArchivoIdentificacionEncargado())) {
                throw new NegocioException("Falta la identificación del encargado.");
            }
        }
        cliente.setRfc(cliente.getRfc().trim().toUpperCase());
        ClienteDTO registrado = clienteBO.registrar(cliente);
        if (registrado == null) {
            throw new NegocioException("No se pudo registrar el cliente.");
        }
        return registrado;
    }

    private boolean correoValido(String correo) {
        return correo != null && correo.trim().matches(CORREO);
    }

    private boolean telefonoValido(String telefono) {
        return telefono != null && telefono.trim().matches(TELEFONO);
    }

    private boolean rfcValido(String rfc) {
        return rfc != null && rfc.trim().toUpperCase().matches(RFC);
    }

    private boolean textoVacio(String texto) {
        return texto == null || texto.isBlank();
    }

    // Un filtro vacío deja pasar a todos; si no, se busca sin acentos ni mayúsculas
    private boolean coincide(String dato, String filtro) {
        return textoVacio(filtro) || sinAcentos(dato).contains(sinAcentos(filtro));
    }

    private String sinAcentos(String texto) {
        if (texto == null) {
            return "";
        }
        return Normalizer.normalize(texto, Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase().trim();
    }
}
