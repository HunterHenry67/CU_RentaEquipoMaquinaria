package DTO_negocio;

import java.time.LocalDate;
import java.time.LocalTime;

public class DevolucionDTO implements java.io.Serializable {

    private Long idDevolucion;
    private String folio;
    private LocalDate fechaDevolucion;
    private LocalTime horaDevolucion;
    private Integer diasRetraso;
    private String estadoDevolucion;
    private String estadoPago;
    private ContratacionRentaDTO contratacion;

    public DevolucionDTO() {
    }

    public DevolucionDTO(Long idDevolucion, String folio, LocalDate fechaDevolucion, LocalTime horaDevolucion, Integer diasRetraso, String estadoDevolucion, String estadoPago, ContratacionRentaDTO contratacion) {
        this.idDevolucion = idDevolucion;
        this.folio = folio;
        this.fechaDevolucion = fechaDevolucion;
        this.horaDevolucion = horaDevolucion;
        this.diasRetraso = diasRetraso;
        this.estadoDevolucion = estadoDevolucion;
        this.estadoPago = estadoPago;
        this.contratacion = contratacion;
    }

    public Long getIdDevolucion() {
        return idDevolucion;
    }

    public void setIdDevolucion(Long idDevolucion) {
        this.idDevolucion = idDevolucion;
    }

    public String getFolio() {
        return folio;
    }

    public void setFolio(String folio) {
        this.folio = folio;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public LocalTime getHoraDevolucion() {
        return horaDevolucion;
    }

    public void setHoraDevolucion(LocalTime horaDevolucion) {
        this.horaDevolucion = horaDevolucion;
    }

    public Integer getDiasRetraso() {
        return diasRetraso;
    }

    public void setDiasRetraso(Integer diasRetraso) {
        this.diasRetraso = diasRetraso;
    }

    public String getEstadoDevolucion() {
        return estadoDevolucion;
    }

    public void setEstadoDevolucion(String estadoDevolucion) {
        this.estadoDevolucion = estadoDevolucion;
    }

    public String getEstadoPago() {
        return estadoPago;
    }

    public void setEstadoPago(String estadoPago) {
        this.estadoPago = estadoPago;
    }

    public ContratacionRentaDTO getContratacion() {
        return contratacion;
    }

    public void setContratacion(ContratacionRentaDTO contratacion) {
        this.contratacion = contratacion;
    }
}
