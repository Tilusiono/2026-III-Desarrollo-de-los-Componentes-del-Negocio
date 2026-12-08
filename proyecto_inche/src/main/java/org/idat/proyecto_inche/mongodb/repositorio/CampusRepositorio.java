package org.idat.proyecto_inche.mongodb.repositorio;

import org.idat.proyecto_inche.mongodb.modelo.Campus;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface CampusRepositorio extends MongoRepository<Campus,String> {

    List<Campus> findByNombreStartingWith(String letraInicial);


}


