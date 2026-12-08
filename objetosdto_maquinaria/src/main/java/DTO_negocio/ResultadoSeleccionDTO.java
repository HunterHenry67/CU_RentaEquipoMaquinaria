package DTO_negocio;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Resultado de elegir una unidad: si se acepta, el motivo si no, y la unidad con sus daños.
 */
public class ResultadoSeleccionDTO implements Serializable {

    private Boolean aceptada;
    private String motivo;
    private UnidadFisicaDTO unidad;
    private List<DetalleDanioDTO> danos;

    public ResultadoSeleccionDTO() {
        this.danos = new ArrayList<>();
    }

    public ResultadoSeleccionDTO(Boolean aceptada, String motivo, UnidadFisicaDTO unidad, List<DetalleDanioDTO> danos) {
        this.aceptada = aceptada;
        this.motivo = motivo;
        this.unidad = unidad;
        this.danos = danos == null ? new ArrayList<>() : new ArrayList<>(danos);
    }

    public Boolean getAceptada() {
        return aceptada;
    }

    public void setAceptada(Boolean aceptada) {
        this.aceptada = aceptada;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public UnidadFisicaDTO getUnidad() {
        return unidad;
    }

    public void setUnidad(UnidadFisicaDTO unidad) {
        this.unidad = unidad;
    }

    public List<DetalleDanioDTO> getDanos() {
        return danos;
    }

    public void setDanos(List<DetalleDanioDTO> danos) {
        this.danos = danos == null ? new ArrayList<>() : new ArrayList<>(danos);
    }
}
