package org.idat.proyecto_inche.sqlserver.repositorio;

import org.idat.proyecto_inche.sqlserver.modelo.Asistencia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AsistenciaRepositorio extends JpaRepository<Asistencia, Long> {
}
