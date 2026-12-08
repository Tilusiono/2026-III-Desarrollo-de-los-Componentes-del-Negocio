package org.idat.proyecto_inche.mysql.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record ReemplazarHorariosRequest(
        @NotEmpty List<@Valid HorarioGrupoRequest> horarios,
        Boolean forzarError
) {}
