package org.idat.proyecto_inche.sqlserver.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UsuarioJwtRequest(
        @NotBlank(message = "El usuario es obligatorio")
        @Size(max = 50, message = "El usuario admite max 50 caracteres")
        String username,
        @NotBlank(message = "La clave es obligatoria")
        @Size(min = 6, max = 60, message = "La clave debe tener entre 6 y 60 caracteres")
        String password,
        @Pattern(regexp = "USER|ADMIN", message = "El rol debe ser USER o ADMIN")
        String rol
) {
}


