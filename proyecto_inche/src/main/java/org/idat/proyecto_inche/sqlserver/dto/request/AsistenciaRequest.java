package org.idat.proyecto_inche.sqlserver.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record AsistenciaRequest(
        @NotBlank(message = "El alumno es obligatorio")
        String alumnoId,
        @NotNull(message = "La fecha es obligatoria")
        LocalDate fecha,
        Boolean presente
) {
}
