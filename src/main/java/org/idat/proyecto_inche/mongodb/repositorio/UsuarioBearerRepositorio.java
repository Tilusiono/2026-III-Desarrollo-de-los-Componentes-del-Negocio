package org.idat.proyecto_inche.mongodb.repositorio;

import org.idat.proyecto_inche.mongodb.modelo.UsuarioBearer;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UsuarioBearerRepositorio extends MongoRepository<UsuarioBearer, String> {

    Optional<UsuarioBearer> findByUsername(String username);

    boolean existsByUsername(String username);
}