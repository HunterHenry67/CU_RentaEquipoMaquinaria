package dominio;

public record RequerimientoTecnicoEntidad(
        String caracteristica,
        Double valorRequerido,
        String unidadMedida,
        String tipoLimite) {
}
