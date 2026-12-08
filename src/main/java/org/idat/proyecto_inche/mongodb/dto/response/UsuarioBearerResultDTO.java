package org.idat.proyecto_inche.mongodb.dto.response;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioBearerResultDTO {
    private String id;
    private String username;
    private String rol;
}