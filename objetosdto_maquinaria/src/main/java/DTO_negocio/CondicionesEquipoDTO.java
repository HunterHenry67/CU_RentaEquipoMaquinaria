package DTO_negocio;

import java.util.ArrayList;
import java.util.List;

public class CondicionesEquipoDTO implements java.io.Serializable {

    private Long idCondiciones;
    private String folio;
    private String numeroEconomico;
    private String estadoEstructura;
    private String estadoSistemaHidraulico;
    private String estadoTrenRodaje;
    private String estadoMotor;
    private String observacion;
    private List<String> fotos = new ArrayList<>();
    private List<DañoDTO> daños = new ArrayList<>();
    private List<RevisionAccesorioDTO> revisionesAccesorios = new ArrayList<>();

    public CondicionesEquipoDTO() {
    }

    public CondicionesEquipoDTO(Long idCondiciones, String folio, String numeroEconomico, String estadoEstructura, String estadoSistemaHidraulico, String estadoTrenRodaje, String estadoMotor, String observacion, List<String> fotos, List<DañoDTO> daños, List<RevisionAccesorioDTO> revisionesAccesorios) {
        this.idCondiciones = idCondiciones;
        this.folio = folio;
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

    public String getFolio() {
        return folio;
    }

    public void setFolio(String folio) {
        this.folio = folio;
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

    public List<DañoDTO> getDaños() {
        return daños;
    }

    public void setDaños(List<DañoDTO> daños) {
        this.daños = daños;
    }

    public List<RevisionAccesorioDTO> getRevisionesAccesorios() {
        return revisionesAccesorios;
    }

    public void setRevisionesAccesorios(List<RevisionAccesorioDTO> revisionesAccesorios) {
        this.revisionesAccesorios = revisionesAccesorios;
    }
}
