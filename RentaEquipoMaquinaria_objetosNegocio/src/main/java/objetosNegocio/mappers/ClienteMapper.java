/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.mappers;

import dominio.ClienteEmpresaEntidad;
import dominio.ClienteEntidad;
import DTO_negocio.ClienteDTO;
import DTO_negocio.ClienteEmpresaDTO;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author BALAMRUSH
 */
public class ClienteMapper {
    
    public static ClienteEntidad aEntidad(ClienteDTO dto){
        if(dto == null){
            return null;
        }
        ClienteEntidad entidad;
        if(dto instanceof ClienteEmpresaDTO empresaDTO){
            ClienteEmpresaEntidad entidadEmpresa = new ClienteEmpresaEntidad();
            entidadEmpresa.setNombreEncargadoEmpresa(empresaDTO.getNombreEncargadoEmpresa());
            entidadEmpresa.setTelefonoEncargadoEmpresa(empresaDTO.getTelefonoEncargadoEmpresa());
            entidadEmpresa.setPuestoEncargadoEmpresa(empresaDTO.getPuestoEncargadoEmpresa());
            entidadEmpresa.setArchivoIdentificacionEncargado(empresaDTO.getArchivoIdentificacionEncargado());
            entidad = entidadEmpresa;
        }else{
            entidad = new ClienteEntidad();
        }
        
        entidad.setIdCliente(dto.getIdCliente());
        entidad.setNombre(dto.getNombre());
        entidad.setRfc(dto.getRfc());
        entidad.setTelefono(dto.getTelefono());
        entidad.setCorreo(dto.getCorreo());
        entidad.setTipoCliente(dto.getTipoCliente());
        return entidad;
    }
    
    public static ClienteDTO aDTO(ClienteEntidad cliente){
        if(cliente == null){
            return null;
        }
        ClienteDTO dto;
        if(cliente instanceof ClienteEmpresaEntidad empresaEntidad){
            ClienteEmpresaDTO dtoEmpresa = new ClienteEmpresaDTO();
            dtoEmpresa.setNombreEncargadoEmpresa(empresaEntidad.getNombreEncargadoEmpresa());
            dtoEmpresa.setTelefonoEncargadoEmpresa(empresaEntidad.getTelefonoEncargadoEmpresa());
            dtoEmpresa.setPuestoEncargadoEmpresa(empresaEntidad.getPuestoEncargadoEmpresa());
            dtoEmpresa.setArchivoIdentificacionEncargado(empresaEntidad.getArchivoIdentificacionEncargado());
            dto = dtoEmpresa;
        }else{
            dto = new ClienteDTO();
        }
        dto.setIdCliente(cliente.getIdCliente());
        dto.setNombre(cliente.getNombre());
        dto.setRfc(cliente.getRfc());
        dto.setTelefono(cliente.getTelefono());
        dto.setCorreo(cliente.getCorreo());  
        dto.setTipoCliente(cliente.getTipoCliente());
        return dto;
    }

    public static List<ClienteDTO> aDTOLista(List<ClienteEntidad> clientes) {
        List<ClienteDTO> lista = new ArrayList<>();
        if (clientes != null) {
            for (ClienteEntidad cliente : clientes) {
                lista.add(aDTO(cliente));
            }
        }
        return lista;
    }
}
