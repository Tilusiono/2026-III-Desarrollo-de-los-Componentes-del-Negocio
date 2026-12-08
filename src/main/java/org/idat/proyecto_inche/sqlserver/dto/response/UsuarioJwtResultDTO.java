package org.idat.proyecto_inche.sqlserver.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioJwtResultDTO {
    private Long id;
    private String username;
    private String rol;
}
