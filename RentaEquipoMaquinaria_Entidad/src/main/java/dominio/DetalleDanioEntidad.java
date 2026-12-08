package dominio;

/**
 * Daño del reporte de la unidad (el DetalleDanioEntidad del CU-06).
 */
public class DetalleDanioEntidad {

    private Long idDano;
    private Long idUnidad;
    private String descripcion;
    private String gravedad;
    private Boolean atendido;

    public DetalleDanioEntidad() {
    }

    public DetalleDanioEntidad(Long idDano, Long idUnidad, String descripcion, String gravedad, Boolean atendido) {
        this.idDano = idDano;
        this.idUnidad = idUnidad;
        this.descripcion = descripcion;
        this.gravedad = gravedad;
        this.atendido = atendido;
    }

    public Long getIdDano() {
        return idDano;
    }

    public void setIdDano(Long idDano) {
        this.idDano = idDano;
    }

    public Long getIdUnidad() {
        return idUnidad;
    }

    public void setIdUnidad(Long idUnidad) {
        this.idUnidad = idUnidad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getGravedad() {
        return gravedad;
    }

    public void setGravedad(String gravedad) {
        this.gravedad = gravedad;
    }

    public Boolean getAtendido() {
        return atendido;
    }

    public void setAtendido(Boolean atendido) {
        this.atendido = atendido;
    }
}
