package DTO_negocio;

import java.util.ArrayList;
import java.util.List;

public class UnidadRentadaDTO implements java.io.Serializable {

    private UnidadFisicaDTO unidad;
    private String nombreEquipo;
    private List<AccesorioDTO> accesorios = new ArrayList<>();

    public UnidadRentadaDTO() {
    }

    public UnidadRentadaDTO(UnidadFisicaDTO unidad, String nombreEquipo, List<AccesorioDTO> accesorios) {
        this.unidad = unidad;
        this.nombreEquipo = nombreEquipo;
        this.accesorios = accesorios;
    }

    public UnidadFisicaDTO getUnidad() {
        return unidad;
    }

    public void setUnidad(UnidadFisicaDTO unidad) {
        this.unidad = unidad;
    }

    public String getNombreEquipo() {
        return nombreEquipo;
    }

    public void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    public List<AccesorioDTO> getAccesorios() {
        return accesorios;
    }

    public void setAccesorios(List<AccesorioDTO> accesorios) {
        this.accesorios = accesorios;
    }
}
