package org.idat.proyecto_inche.mongodb.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TokenBearerResultDTO {
    private String token;
    private String tipo = "Bearer";
    private long expiraEnHoras;
}