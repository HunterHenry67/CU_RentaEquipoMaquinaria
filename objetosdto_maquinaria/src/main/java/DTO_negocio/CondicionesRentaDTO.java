/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO_negocio;

import java.util.ArrayList;
import java.util.List;

/**
 *
 *
 * @author rafaelgb
 */
public class CondicionesRentaDTO {

    private EquipoDTO equipo;
    private Integer diasRenta;
    private List<AccesorioDTO> accesorios = new ArrayList<>();

    public CondicionesRentaDTO() {
    }

    public CondicionesRentaDTO(EquipoDTO equipo, Integer diasRenta, List<AccesorioDTO> accesorios) {
        this.equipo = equipo;
        this.diasRenta = diasRenta;
        this.accesorios = accesorios;
    }

    public EquipoDTO getEquipo() {
        return equipo;
    }

    public void setEquipo(EquipoDTO equipo) {
        this.equipo = equipo;
    }

    public Integer getDiasRenta() {
        return diasRenta;
    }

    public void setDiasRenta(Integer diasRenta) {
        this.diasRenta = diasRenta;
    }

    public List<AccesorioDTO> getAccesorios() {
        return accesorios;
    }

    public void setAccesorios(List<AccesorioDTO> accesorios) {
        this.accesorios = accesorios;
    }

}
