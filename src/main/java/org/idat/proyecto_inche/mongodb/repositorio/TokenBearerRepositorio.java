package org.idat.proyecto_inche.mongodb.repositorio;

import org.idat.proyecto_inche.mongodb.modelo.TokenBearer;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface TokenBearerRepositorio extends MongoRepository<TokenBearer, String> {

    Optional<TokenBearer> findByTokenHash(String tokenHash);

    void deleteByTokenHash(String tokenHash);
}