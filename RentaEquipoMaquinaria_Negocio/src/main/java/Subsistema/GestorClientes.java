/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Subsistema;

import BOs.IClienteBO;
import Excepciones.NegocioException;
import Utilidades.ValidadorCliente;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import objetosdto.ClienteDTO;
import objetosdto.ClienteEmpresaDTO;
import objetosdto.RequisitoRentaDTO;

/**
 *
 * @author BALAMRUSH
 */
public class GestorClientes {

    private IClienteBO clienteBO;

    public GestorClientes(IClienteBO clienteBO) {
        this.clienteBO = clienteBO;
    }

    public List<ClienteDTO> buscarPorFiltro(String rfc, String nombre, String tipo, String telefono) {
        List<ClienteDTO> clientesFiltrados = new ArrayList<>();
        List<ClienteDTO> clientes = clienteBO.obtenerClientes();
        for (ClienteDTO cliente : clientes) {
            boolean clienteEncontrado = true;
            if (rfc != null && !rfc.isBlank() && !cliente.getRfc().toLowerCase().contains(rfc.trim().toLowerCase())) {
                clienteEncontrado = false;
            }
            if (nombre != null && !nombre.isBlank()) {
                String buscado = Normalizer.normalize(nombre.trim(), Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase();
                String actual = Normalizer.normalize(cliente.getNombre(), Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase();
                if (!actual.contains(buscado)) {
                    clienteEncontrado = false;
                }
            }
            if (telefono != null && !telefono.isEmpty() && !cliente.getTelefono().equalsIgnoreCase(telefono)) {
                clienteEncontrado = false;
            }
            if (tipo != null && !tipo.isBlank()) {
                if (tipo.equalsIgnoreCase("Empresa") && !(cliente instanceof ClienteEmpresaDTO)) {
                    clienteEncontrado = false;
                }
                if (tipo.equalsIgnoreCase("Particular") && cliente instanceof ClienteEmpresaDTO) {
                    clienteEncontrado = false;
                }
            }
            if (clienteEncontrado) {
                clientesFiltrados.add(cliente);
            }
        }
        return clientesFiltrados;
    }


    public boolean registrar(ClienteDTO cliente) throws NegocioException {

        if (!ValidadorCliente.correoValido(cliente.getCorreo())) {
            throw new NegocioException("Favor de colocar un correo válido.");
        }
        if (!ValidadorCliente.telefonoValido(cliente.getTelefono())) {
            throw new NegocioException("Favor de colocar un teléfono válido.");
        }
        if (!ValidadorCliente.rfcValido(cliente.getRfc())) {
            throw new NegocioException("Favor de colocar un RFC válido.");
        }
        if (cliente instanceof ClienteEmpresaDTO empresa) {
            if (!ValidadorCliente.telefonoValido(empresa.getTelefonoEncargadoEmpresa())) {
                throw new NegocioException("Favor de colocar un teléfono válido.");
            }
            if (ValidadorCliente.textoVacio(empresa.getArchivoIdentificacionEncargado())) {
                throw new NegocioException("Favor de colocar el archivo de su identificación.");
            }
        }
        ClienteDTO clienteExistente = clienteBO.buscarPorRFC(cliente.getRfc());
        if (clienteExistente != null) {
            throw new NegocioException("El cliente con el RFC ingresado ya existe.");
        }
        clienteBO.registrar(cliente);
        return true;
    }

    
    public boolean cumpleRequisitos(List<RequisitoRentaDTO> requisitos) {
        if (requisitos == null) {
            return false;
        }
        for (RequisitoRentaDTO requisito : requisitos) {
            if (requisito.getEsObligatorio() && "Pendiente".equals(requisito.getEstadoRequisito())) {
                return false;
            }
        }
        return true;
    }
}
