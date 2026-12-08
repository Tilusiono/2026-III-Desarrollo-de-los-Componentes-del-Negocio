package org.idat.proyecto_inche.mongodb.repositorio;

import org.idat.proyecto_inche.mongodb.modelo.Alumno;
import org.idat.proyecto_inche.mongodb.modelo.Estado;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

//public interface AlumnoRepositorio extends JpaRepository<Alumno,Integer> {
@Repository
    public interface AlumnoRepositorio extends MongoRepository<Alumno,String> {

    //https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html?utm_source=chatgpt.com

    Optional<List<Alumno>> findByCategoriaAndEstado(Integer categoria, Estado estado);


/*
    @Query("""
    SELECT a FROM Alumno a
    WHERE a.NP BETWEEN :minNP AND :maxNP
      AND a.NF BETWEEN :minNF AND :maxNF
    """)
    List<Alumno> buscarPorRangoNotas(
            @Param("minNP") Double minNP,
            @Param("maxNP") Double maxNP,
            @Param("minNF") Double minNF,
            @Param("maxNF") Double maxNF
    );

    Optional<List<Alumno>> findByNPBetweenAndNFBetween(Double minNP,Double maxNP, Double minNF, Double maxNF);
*/

    Optional<List<Alumno>> findByNPLessThanEqualOrNFLessThanEqual(Double nota1 , Double nota2);
/*
    @Query("""
    SELECT a FROM Alumno a
    WHERE a.NP <= :np OR a.NF <= :nf
    """)
    Optional<List<Alumno>> buscarPorNotas( @Param("np") Double np, @Param("nf") Double nf);
*/
}


