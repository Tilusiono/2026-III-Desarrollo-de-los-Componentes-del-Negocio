package org.idat.proyecto_inche.mysql.repositorio;

import org.idat.proyecto_inche.mysql.modelo.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepositorio extends JpaRepository<Curso, Long> {
}
