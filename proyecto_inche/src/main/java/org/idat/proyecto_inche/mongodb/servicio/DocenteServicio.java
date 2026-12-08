package org.idat.proyecto_inche.mongodb.servicio;

import lombok.extern.slf4j.Slf4j;
import org.idat.proyecto_inche.mongodb.dto.request.DocenteRequest;
import org.idat.proyecto_inche.mongodb.dto.response.DocenteResultDTO;
import org.idat.proyecto_inche.mongodb.mapper.DocenteMapper;
import org.idat.proyecto_inche.mongodb.modelo.Docente;
import org.idat.proyecto_inche.mongodb.repositorio.DocenteRepositorio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@Slf4j
public class DocenteServicio {

    private final DocenteRepositorio docenteRepositorio;
    public DocenteServicio(DocenteRepositorio docenteRepositorio) {
        this.docenteRepositorio = docenteRepositorio;
    }

    //OBTENER POR ID
    public Optional<Docente> getbyIdDocente(String id){
        log.info("Iniciando el proceso de consultar el docente");
        return docenteRepositorio.findById(id);
    }


    public Docente getbyIdDocente2(String id){
        log.info("Iniciando el proceso de consultar el docente");

        try {

            Optional<Docente> doc = docenteRepositorio.findById(id);
            if (doc.isPresent()) {
                return doc.get();
            }

        }catch(Exception e){
            log.error("Iniciando el proceso de consultar el docente");
        }
        return null;

    }


    public ResponseEntity<DocenteResultDTO> getbyIdDocente3(String id){
        Optional<Docente> docenteEncontrado = docenteRepositorio.findById(id);
        if(docenteEncontrado.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        DocenteResultDTO doc = DocenteMapper.ConvertirClaseaResultDTO(docenteEncontrado.get());
        return ResponseEntity.ok(doc);
    }




    //OBTENER TODOS
    public List<Docente> getAllDocentes(){
        return docenteRepositorio.findAll();
    }
    //AGREGAR
    public DocenteResultDTO saveDocente(DocenteRequest docente){
        Docente d= DocenteMapper.ConvetirRecordaClase(docente);
        d = docenteRepositorio.save(d);
        return DocenteMapper.ConvertirClaseaResultDTO(d);
    }

    //MODIFICAR
    public Optional<DocenteResultDTO> updateDocente(String id ,DocenteRequest docente){
        if(docenteRepositorio.findById(id).isPresent()){
            Docente d= DocenteMapper.ConvetirRecordaClase(docente);
            d = docenteRepositorio.save(d);
          return  Optional.of(DocenteMapper.ConvertirClaseaResultDTO(d));
        }
        return Optional.empty();
    }

    //DELETE
    public boolean deleteDocente(String id){
        if(docenteRepositorio.findById(id).isPresent()){
            docenteRepositorio.deleteById(id);
            return true;
        }
        return false;
    }



}
