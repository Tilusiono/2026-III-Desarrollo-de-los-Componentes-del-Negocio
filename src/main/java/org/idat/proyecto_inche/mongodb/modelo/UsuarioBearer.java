package org.idat.proyecto_inche.mongodb.modelo;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Document(collection = "UsuarioBearer")
public class UsuarioBearer {
    @Id
    private String id;
    private String username;
    private String password;
    private String rol;
    private Boolean activo = true;
}