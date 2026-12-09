/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.mappers;

import DTO_negocio.MantenimientoPreventivoDTO;
import dominio.MantenimientoPreventivoEntidad;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author alexg
 */
public class MantenimientoPreventivoMapper {

    private MantenimientoPreventivoMapper() {
    }

    public static MantenimientoPreventivoEntidad aEntidad(MantenimientoPreventivoDTO dto) {

        if (dto == null) {
            return null;
        }

        MantenimientoPreventivoEntidad entidad = new MantenimientoPreventivoEntidad();

        entidad.setIdMantenimientoPreventivo(dto.getIdMantenimientoPreventivo());
        entidad.setIdUnidad(dto.getIdUnidad());
        entidad.setFechaInicio(dto.getFechaInicio());
        entidad.setFechaFin(dto.getFechaFin());
        entidad.setMotivo(dto.getMotivo());
        entidad.setEstado(dto.getEstado());

        return entidad;
    }

    public static MantenimientoPreventivoDTO aDTO(MantenimientoPreventivoEntidad entidad) {

        if (entidad == null) {
            return null;
        }

        return new MantenimientoPreventivoDTO(entidad.getIdMantenimientoPreventivo(), entidad.getIdUnidad(), entidad.getFechaInicio(), entidad.getFechaFin(), entidad.getMotivo(), entidad.getEstado());
    }

    public static List<MantenimientoPreventivoDTO> aDTOLista(List<MantenimientoPreventivoEntidad> mantenimientos) {

        List<MantenimientoPreventivoDTO> lista = new ArrayList<>();

        if (mantenimientos != null) {
            for (MantenimientoPreventivoEntidad entidad : mantenimientos) {
                lista.add(aDTO(entidad));
            }
        }

        return lista;
    }

    public static List<MantenimientoPreventivoEntidad> aEntidadLista(List<MantenimientoPreventivoDTO> dtos) {

        List<MantenimientoPreventivoEntidad> lista = new ArrayList<>();

        if (dtos != null) {
            for (MantenimientoPreventivoDTO dto : dtos) {
                lista.add(aEntidad(dto));
            }
        }

        return lista;
    }
}
