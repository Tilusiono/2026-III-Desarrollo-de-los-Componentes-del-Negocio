package org.idat.proyecto_inche.sqlserver.dto.request;

import jakarta.validation.constraints.NotBlank;

public record LoginJwtRequest(
        @NotBlank(message = "El usuario es obligatorio")
        String username,
        @NotBlank(message = "La clave es obligatoria")
        String password
) {
}
