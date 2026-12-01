/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dominio;

import java.util.List;

/**
 *
 * @author BALAMRUSH
 */
public class EquipoEntidad {
    
    private Long idEquipo;
    private String marca;
    private String modelo;
    private Double potencia;
    private Double peso;
    private Double anchoOperacion;
    private Double profundidadExcavacion;
    private Double costoDiario;
    private Double depositoGarantia;
    private List<AccesorioEntidad> accesorios;

    public EquipoEntidad() {
    }

    public EquipoEntidad(Long idEquipo, String marca, String modelo, Double potencia, Double peso, Double anchoOperacion, Double profundidadExcavacion, Double costoDiario, List<AccesorioEntidad> accesorios) {
        this.idEquipo = idEquipo;
        this.marca = marca;
        this.modelo = modelo;
        this.potencia = potencia;
        this.peso = peso;
        this.anchoOperacion = anchoOperacion;
        this.profundidadExcavacion = profundidadExcavacion;
        this.costoDiario = costoDiario;
        this.accesorios = accesorios;
    }

    public Long getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(Long idEquipo) {
        this.idEquipo = idEquipo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Double getPotencia() {
        return potencia;
    }

    public void setPotencia(Double potencia) {
        this.potencia = potencia;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public Double getAnchoOperacion() {
        return anchoOperacion;
    }

    public void setAnchoOperacion(Double anchoOperacion) {
        this.anchoOperacion = anchoOperacion;
    }

    public Double getProfundidadExcavacion() {
        return profundidadExcavacion;
    }

    public void setProfundidadExcavacion(Double profundidadExcavacion) {
        this.profundidadExcavacion = profundidadExcavacion;
    }

    public Double getCostoDiario() {
        return costoDiario;
    }

    public void setCostoDiario(Double costoDiario) {
        this.costoDiario = costoDiario;
    }

    public List<AccesorioEntidad> getAccesorios() {
        return accesorios;
    }

    public void setAccesorios(List<AccesorioEntidad> accesorios) {
        this.accesorios = accesorios;
    }
    
    
    public Double getDepositoGarantia() {
        return depositoGarantia;
    }

    public void setDepositoGarantia(Double depositoGarantia) {
        this.depositoGarantia = depositoGarantia;
    }
}
