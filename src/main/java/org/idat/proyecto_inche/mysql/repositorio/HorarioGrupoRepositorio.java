package org.idat.proyecto_inche.mysql.repositorio;

import org.idat.proyecto_inche.mysql.modelo.HorarioGrupo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HorarioGrupoRepositorio extends JpaRepository<HorarioGrupo, Long> {
    List<HorarioGrupo> findByGrupoId(Long grupoId);
    void deleteByGrupoId(Long grupoId);
}
