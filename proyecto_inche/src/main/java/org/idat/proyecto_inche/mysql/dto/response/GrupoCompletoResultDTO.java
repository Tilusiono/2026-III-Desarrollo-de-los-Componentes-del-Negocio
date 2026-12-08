package org.idat.proyecto_inche.mysql.dto.response;

import java.util.List;

public record GrupoCompletoResultDTO(
        Long grupoId,
        Long detalleGrupoId,
        List<Long> horarioIds,
        List<Long> grupoSalonIds,
        String mensaje
) {}
