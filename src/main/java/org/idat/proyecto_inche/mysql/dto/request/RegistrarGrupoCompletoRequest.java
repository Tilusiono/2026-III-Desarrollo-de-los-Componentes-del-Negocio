package org.idat.proyecto_inche.mysql.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.List;

public record RegistrarGrupoCompletoRequest(
        @NotBlank @Size(max = 120) String nombre,
        @Size(max = 255) String descripcion,
        @Size(max = 100) String docenteId,
        String periodo,
        @NotNull @Positive Integer vacantes,
        @Size(max = 500) String observaciones
        /*
        @NotEmpty List<@Valid HorarioGrupoRequest> horarios,
        @NotEmpty List<@Positive Long> salonIds,
        @NotNull LocalDate fechaInicio,
        LocalDate fechaFin,
        Boolean forzarError*/
) {}
