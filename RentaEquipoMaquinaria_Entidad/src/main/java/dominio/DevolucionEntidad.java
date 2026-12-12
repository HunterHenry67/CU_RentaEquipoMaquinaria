package dominio;

import java.time.LocalDate;
import java.time.LocalTime;

public class DevolucionEntidad {

    private Long idDevolucion;
    private String folio;
    private LocalDate fechaDevolucion;
    private LocalTime horaDevolucion;
    private Integer diasRetraso;
    private String estadoDevolucion;
    private String estadoPago;
    private ContratacionRentaEntidad contratacion;

    public DevolucionEntidad() {
    }

    public DevolucionEntidad(Long idDevolucion, String folio, LocalDate fechaDevolucion, LocalTime horaDevolucion, Integer diasRetraso, String estadoDevolucion, String estadoPago, ContratacionRentaEntidad contratacion) {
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

    public ContratacionRentaEntidad getContratacion() {
        return contratacion;
    }

    public void setContratacion(ContratacionRentaEntidad contratacion) {
        this.contratacion = contratacion;
    }
}
