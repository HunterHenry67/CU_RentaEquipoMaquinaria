package DTO_negocio;

import java.util.ArrayList;
import java.util.List;

public class ResumenDevolucionDTO implements java.io.Serializable {

    private DevolucionDTO devolucion;
    private CargosAdicionalesDTO cargos;
    private List<AccesorioDTO> accesoriosReintegrados = new ArrayList<>();
    private String estadoUnidad;

    public ResumenDevolucionDTO() {
    }

    public ResumenDevolucionDTO(DevolucionDTO devolucion, CargosAdicionalesDTO cargos, List<AccesorioDTO> accesoriosReintegrados, String estadoUnidad) {
        this.devolucion = devolucion;
        this.cargos = cargos;
        this.accesoriosReintegrados = accesoriosReintegrados;
        this.estadoUnidad = estadoUnidad;
    }

    public DevolucionDTO getDevolucion() {
        return devolucion;
    }

    public void setDevolucion(DevolucionDTO devolucion) {
        this.devolucion = devolucion;
    }

    public CargosAdicionalesDTO getCargos() {
        return cargos;
    }

    public void setCargos(CargosAdicionalesDTO cargos) {
        this.cargos = cargos;
    }

    public List<AccesorioDTO> getAccesoriosReintegrados() {
        return accesoriosReintegrados;
    }

    public void setAccesoriosReintegrados(List<AccesorioDTO> accesoriosReintegrados) {
        this.accesoriosReintegrados = accesoriosReintegrados;
    }

    public String getEstadoUnidad() {
        return estadoUnidad;
    }

    public void setEstadoUnidad(String estadoUnidad) {
        this.estadoUnidad = estadoUnidad;
    }
}
