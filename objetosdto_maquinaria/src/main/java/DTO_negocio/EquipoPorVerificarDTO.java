package DTO_negocio;

import java.util.ArrayList;
import java.util.List;

public class EquipoPorVerificarDTO implements java.io.Serializable {

    private UnidadFisicaDTO unidad;
    private List<AccesorioDTO> accesorios = new ArrayList<>();
    private Boolean verificado;

    public EquipoPorVerificarDTO() {
    }

    public EquipoPorVerificarDTO(UnidadFisicaDTO unidad, List<AccesorioDTO> accesorios, Boolean verificado) {
        this.unidad = unidad;
        this.accesorios = accesorios;
        this.verificado = verificado;
    }

    public UnidadFisicaDTO getUnidad() {
        return unidad;
    }

    public void setUnidad(UnidadFisicaDTO unidad) {
        this.unidad = unidad;
    }

    public List<AccesorioDTO> getAccesorios() {
        return accesorios;
    }

    public void setAccesorios(List<AccesorioDTO> accesorios) {
        this.accesorios = accesorios;
    }

    public Boolean getVerificado() {
        return verificado;
    }

    public void setVerificado(Boolean verificado) {
        this.verificado = verificado;
    }
}
