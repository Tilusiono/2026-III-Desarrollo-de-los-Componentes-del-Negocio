package org.idat.proyecto_inche.mongodb.controlador;

import jakarta.validation.Valid;
import org.idat.proyecto_inche.mongodb.dto.request.DocenteRequest;
import org.idat.proyecto_inche.mongodb.dto.response.DocenteResultDTO;
import org.idat.proyecto_inche.mongodb.modelo.Docente;
import org.idat.proyecto_inche.mongodb.servicio.DocenteServicio;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api")
//@AllArgsConstructor
public class DocenteControlador {

    private final DocenteServicio docenteServicio;
    private final Logger log = LoggerFactory.getLogger(this.getClass());

    //@AllArgsConstructor
    public DocenteControlador(DocenteServicio docenteServicio) {
        this.docenteServicio = docenteServicio;
    }

    @GetMapping("/docente")
    public List<Docente> docentes() {
        log.debug("REST request to get all Docentes");
        return docenteServicio.getAllDocentes();
    }

    @GetMapping("/docente1/{id}")
    public Optional<Docente> docentePorId(@PathVariable("id") String id) {
        return docenteServicio.getbyIdDocente(id);
    }

    @GetMapping("/docente2/{id}")
    public Docente docentePorId2(@PathVariable("id") String id) {
        return docenteServicio.getbyIdDocente2(id);
    }

    @GetMapping("/docente3/{id}")
    public ResponseEntity<DocenteResultDTO> docentePorId3(@PathVariable("id") String id) {
        return docenteServicio.getbyIdDocente3(id);
    }

    @PostMapping("/docente")
    public DocenteResultDTO save(@Valid @RequestBody DocenteRequest docente) {
        return docenteServicio.saveDocente(docente);
    }

    @PutMapping("/docente/{id}")
    public Optional<DocenteResultDTO>  modificar(@PathVariable("id") String id,@Valid @RequestBody DocenteRequest docente) {
        return docenteServicio.updateDocente(id,docente);
    }

    @DeleteMapping("/docente/{id}")
    public boolean  eliminar(@PathVariable("id") String id) {
        return docenteServicio.deleteDocente(id);
    }



}
