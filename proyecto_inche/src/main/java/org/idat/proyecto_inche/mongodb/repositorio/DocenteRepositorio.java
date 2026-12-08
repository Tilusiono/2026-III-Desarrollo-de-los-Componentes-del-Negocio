package org.idat.proyecto_inche.mongodb.repositorio;

import org.idat.proyecto_inche.mongodb.modelo.Docente;
//import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DocenteRepositorio extends MongoRepository<Docente,String> {
}
