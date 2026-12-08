package org.idat.proyecto_inche.mongodb.servicio;

import org.idat.proyecto_inche.mongodb.modelo.Campus;
import org.idat.proyecto_inche.mongodb.repositorio.CampusRepositorio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@Service
public class CampusServicio {

    private CampusRepositorio repository;

    public CampusServicio(CampusRepositorio repo) {
        this.repository = repo;
    }

    public ResponseEntity<Campus> obtenerCampus(String id){

            Optional<Campus> campus = repository.findById(id);
            if(campus.isPresent()){
                return new ResponseEntity<>(campus.get(), HttpStatus.OK);
            }else{
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
    }

    public ResponseEntity<List<Campus>> obtenerCampuses(){

        List<Campus> campuses = repository.findAll();
        if(campuses.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(campuses);

    }

    public ResponseEntity<List<Campus>> filtrar(String letraInicial){

        String letraFinal = letraInicial;
        List<Campus> campuses = repository.findByNombreStartingWith(letraInicial);
        if(campuses.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(campuses);

    }

    public ResponseEntity<Campus>  registrarCampus(Campus campus){
        Campus campus1 = repository.save(campus);
        URI location = URI.create("/campus/"+campus1.getId());
        return ResponseEntity.created(location).body(campus1) ;
    }

    public ResponseEntity<Campus> actualizarCampus(String id,Campus campus){
        if(repository.existsById(id)){
            campus.setId(id);
            repository.save(campus);
            return  ResponseEntity.ok(campus);
        }
        return ResponseEntity.notFound().build();
    }

    public ResponseEntity<Void> eliminarCampus(String idCampus){

     try {
         if(repository.existsById(idCampus)){
             repository.deleteById(idCampus);
             return ResponseEntity.ok().build();
         }
         return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
     }catch (Exception ex){

         return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
     }

    }

}
