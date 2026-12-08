package org.idat.proyecto_inche.mongodb.dto.request;
import jakarta.validation.constraints.NotBlank;

public record LoginBearerRequest(
        @NotBlank(message = "El usuario es obligatorio")
        String username,
        @NotBlank(message = "La clave es obligatoria")
        String password
) {
}