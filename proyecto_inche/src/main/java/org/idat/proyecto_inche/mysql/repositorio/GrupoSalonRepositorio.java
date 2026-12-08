package org.idat.proyecto_inche.mysql.repositorio;

import org.idat.proyecto_inche.mysql.modelo.GrupoSalon;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GrupoSalonRepositorio extends JpaRepository<GrupoSalon, Long> {
    Optional<GrupoSalon> findByGrupoIdAndSalonIdAndEstadoTrue(Long grupoId, Long salonId);
}
