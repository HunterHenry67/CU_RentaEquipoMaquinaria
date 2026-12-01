/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package objetosNegocio.mappers;

import DTO_negocio.EquipoDTO;
import dominio.EquipoEntidad;
import java.util.ArrayList;
import java.util.List;

public class EquipoMapper {

    private EquipoMapper() {
    }

    public static EquipoEntidad aEntidad(EquipoDTO dto) {
        if (dto == null) {
            return null;
        }
        EquipoEntidad entidad = new EquipoEntidad(dto.getIdEquipo(), dto.getMarca(), dto.getModelo(), dto.getPotencia(),
                dto.getPeso(), dto.getAnchoOperacion(), dto.getProfundidadExcavacion(), dto.getCostoDiario(),
                AccesorioMapper.aEntidadLista(dto.getAccesorios()));
        entidad.setDepositoGarantia(dto.getDepositoGarantia());
        return entidad;
    }

    public static EquipoDTO aDTO(EquipoEntidad equipo) {
        if (equipo == null) {
            return null;
        }
        return new EquipoDTO(equipo.getIdEquipo(), equipo.getMarca(), equipo.getModelo(), equipo.getPotencia(),
                equipo.getPeso(), equipo.getAnchoOperacion(), equipo.getProfundidadExcavacion(), equipo.getCostoDiario(),
                AccesorioMapper.aDTOLista(equipo.getAccesorios()), equipo.getDepositoGarantia());
    }

    public static List<EquipoDTO> aDTOLista(List<EquipoEntidad> equipos) {
        List<EquipoDTO> lista = new ArrayList<>();
        if (equipos != null) {
            for (EquipoEntidad entidad : equipos) {
                lista.add(aDTO(entidad));
            }
        }
        return lista;
    }

    public static List<EquipoEntidad> aEntidadLista(List<EquipoDTO> dtos) {
        List<EquipoEntidad> lista = new ArrayList<>();
        if (dtos != null) {
            for (EquipoDTO dto : dtos) {
                lista.add(aEntidad(dto));
            }
        }
        return lista;
    }
}
