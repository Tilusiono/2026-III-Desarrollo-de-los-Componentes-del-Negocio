package org.idat.proyecto_inche.sqlserver.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TokenJwtResultDTO {
    private String token;
    private String tipo = "Bearer";
    private long expiraEnMs;
}
