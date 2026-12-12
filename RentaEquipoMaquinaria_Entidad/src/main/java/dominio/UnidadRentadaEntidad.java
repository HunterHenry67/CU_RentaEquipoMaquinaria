package dominio;

import java.util.ArrayList;
import java.util.List;

public class UnidadRentadaEntidad {

    private UnidadFisicaEntidad unidad;
    private String nombreEquipo;
    private List<AccesorioEntidad> accesorios = new ArrayList<>();

    public UnidadRentadaEntidad() {
    }

    public UnidadRentadaEntidad(UnidadFisicaEntidad unidad, String nombreEquipo, List<AccesorioEntidad> accesorios) {
        this.unidad = unidad;
        this.nombreEquipo = nombreEquipo;
        this.accesorios = accesorios;
    }

    public UnidadFisicaEntidad getUnidad() {
        return unidad;
    }

    public void setUnidad(UnidadFisicaEntidad unidad) {
        this.unidad = unidad;
    }

    public String getNombreEquipo() {
        return nombreEquipo;
    }

    public void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    public List<AccesorioEntidad> getAccesorios() {
        return accesorios;
    }

    public void setAccesorios(List<AccesorioEntidad> accesorios) {
        this.accesorios = accesorios;
    }
}
