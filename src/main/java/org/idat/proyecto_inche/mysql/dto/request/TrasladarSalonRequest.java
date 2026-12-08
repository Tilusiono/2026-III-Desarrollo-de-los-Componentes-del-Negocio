package org.idat.proyecto_inche.mysql.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record TrasladarSalonRequest(
        @NotNull @Positive Long salonOrigenId,
        @NotNull @Positive Long salonDestinoId,
        @NotNull LocalDate fechaTraslado,
        Boolean forzarError
) {}
