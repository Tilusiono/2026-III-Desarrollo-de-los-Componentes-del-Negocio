package org.idat.proyecto_inche.mysql.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CursoRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message = "El nombre admite max 100 caracteres")
        String nombre,
        @Positive(message = "Los creditos deben ser mayor a 0")
        Integer creditos
) {
}
