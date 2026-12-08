package org.idat.proyecto_inche.sqlserver.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class AsistenciaResultDTO {
    private Long id;
    private String alumnoId;
    private LocalDate fecha;
    private Boolean presente;
}
