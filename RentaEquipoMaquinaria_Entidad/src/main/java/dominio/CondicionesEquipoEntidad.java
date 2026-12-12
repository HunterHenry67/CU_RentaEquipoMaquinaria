package dominio;

import java.util.ArrayList;
import java.util.List;

public class CondicionesEquipoEntidad {

    private Long idCondiciones;
    private String numeroEconomico;
    private String estadoEstructura;
    private String estadoSistemaHidraulico;
    private String estadoTrenRodaje;
    private String estadoMotor;
    private String observacion;
    private List<String> fotos = new ArrayList<>();
    private List<DañoEntidad> daños = new ArrayList<>();
    private List<RevisionAccesorioEntidad> revisionesAccesorios = new ArrayList<>();

    public CondicionesEquipoEntidad() {
    }

    public CondicionesEquipoEntidad(Long idCondiciones, String numeroEconomico, String estadoEstructura, String estadoSistemaHidraulico, String estadoTrenRodaje, String estadoMotor, String observacion, List<String> fotos, List<DañoEntidad> daños, List<RevisionAccesorioEntidad> revisionesAccesorios) {
        this.idCondiciones = idCondiciones;
        this.numeroEconomico = numeroEconomico;
        this.estadoEstructura = estadoEstructura;
        this.estadoSistemaHidraulico = estadoSistemaHidraulico;
        this.estadoTrenRodaje = estadoTrenRodaje;
        this.estadoMotor = estadoMotor;
        this.observacion = observacion;
        this.fotos = fotos;
        this.daños = daños;
        this.revisionesAccesorios = revisionesAccesorios;
    }

    public Long getIdCondiciones() {
        return idCondiciones;
    }

    public void setIdCondiciones(Long idCondiciones) {
        this.idCondiciones = idCondiciones;
    }

    public String getNumeroEconomico() {
        return numeroEconomico;
    }

    public void setNumeroEconomico(String numeroEconomico) {
        this.numeroEconomico = numeroEconomico;
    }

    public String getEstadoEstructura() {
        return estadoEstructura;
    }

    public void setEstadoEstructura(String estadoEstructura) {
        this.estadoEstructura = estadoEstructura;
    }

    public String getEstadoSistemaHidraulico() {
        return estadoSistemaHidraulico;
    }

    public void setEstadoSistemaHidraulico(String estadoSistemaHidraulico) {
        this.estadoSistemaHidraulico = estadoSistemaHidraulico;
    }

    public String getEstadoTrenRodaje() {
        return estadoTrenRodaje;
    }

    public void setEstadoTrenRodaje(String estadoTrenRodaje) {
        this.estadoTrenRodaje = estadoTrenRodaje;
    }

    public String getEstadoMotor() {
        return estadoMotor;
    }

    public void setEstadoMotor(String estadoMotor) {
        this.estadoMotor = estadoMotor;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public List<String> getFotos() {
        return fotos;
    }

    public void setFotos(List<String> fotos) {
        this.fotos = fotos;
    }

    public List<DañoEntidad> getDaños() {
        return daños;
    }

    public void setDaños(List<DañoEntidad> daños) {
        this.daños = daños;
    }

    public List<RevisionAccesorioEntidad> getRevisionesAccesorios() {
        return revisionesAccesorios;
    }

    public void setRevisionesAccesorios(List<RevisionAccesorioEntidad> revisionesAccesorios) {
        this.revisionesAccesorios = revisionesAccesorios;
    }
}
