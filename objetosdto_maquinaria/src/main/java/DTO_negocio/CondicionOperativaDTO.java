package DTO_negocio;

import java.io.Serializable;

/**
 * Lo que muestra Condición Operativa.
 */
public class CondicionOperativaDTO implements Serializable {

    private UnidadFisicaDTO unidad;
    private Integer danosAtendidos;
    private Integer totalDanos;

    public CondicionOperativaDTO() {
    }

    public CondicionOperativaDTO(UnidadFisicaDTO unidad, Integer danosAtendidos, Integer totalDanos) {
        this.unidad = unidad;
        this.danosAtendidos = danosAtendidos;
        this.totalDanos = totalDanos;
    }

    public UnidadFisicaDTO getUnidad() {
        return unidad;
    }

    public void setUnidad(UnidadFisicaDTO unidad) {
        this.unidad = unidad;
    }

    public Integer getDanosAtendidos() {
        return danosAtendidos;
    }

    public void setDanosAtendidos(Integer danosAtendidos) {
        this.danosAtendidos = danosAtendidos;
    }

    public Integer getTotalDanos() {
        return totalDanos;
    }

    public void setTotalDanos(Integer totalDanos) {
        this.totalDanos = totalDanos;
    }
}
