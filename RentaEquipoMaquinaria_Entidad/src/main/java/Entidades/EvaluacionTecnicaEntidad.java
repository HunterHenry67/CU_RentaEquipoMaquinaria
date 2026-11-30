package Entidades;

import java.time.LocalDate;

public record EvaluacionTecnicaEntidad(
        String resultado,
        String motivoIncumplimiento,
        LocalDate fechaEvaluacion,
        EquipoEntidad recomendado,
        EquipoEntidad alternativo) {
}
