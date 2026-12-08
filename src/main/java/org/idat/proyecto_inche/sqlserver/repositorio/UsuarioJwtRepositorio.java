package org.idat.proyecto_inche.sqlserver.repositorio;

import org.idat.proyecto_inche.sqlserver.modelo.UsuarioJwt;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioJwtRepositorio extends JpaRepository<UsuarioJwt, Long> {

    Optional<UsuarioJwt> findByUsername(String username);

    boolean existsByUsername(String username);
}
