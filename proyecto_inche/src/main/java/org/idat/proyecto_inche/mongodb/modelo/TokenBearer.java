package org.idat.proyecto_inche.mongodb.modelo;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Getter
@Setter
@Document(collection = "TokenBearer")
public class TokenBearer {

    @Id
    private String id;
    private String tokenHash;
    private String username;
    private Instant expiraEn;
}