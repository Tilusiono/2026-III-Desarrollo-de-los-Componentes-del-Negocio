package org.idat.proyecto_inche.mysql.controlador;

import jakarta.validation.Valid;
import org.idat.proyecto_inche.mysql.dto.request.RegistrarGrupoCompletoRequest;
import org.idat.proyecto_inche.mysql.dto.response.GrupoCompletoResultDTO;
import org.idat.proyecto_inche.mysql.servicio.TransaccionGrupoServicio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/trx/grupos")
@PreAuthorize("hasAnyRole('ADMIN,USER')")
public class TransaccionGrupoControlador {

    private final TransaccionGrupoServicio servicio;


    public TransaccionGrupoControlador(TransaccionGrupoServicio servicio) {
        this.servicio = servicio;
    }

    @PostMapping()
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<GrupoCompletoResultDTO> registrar(@Valid @RequestBody RegistrarGrupoCompletoRequest request){
        return  ResponseEntity.status(HttpStatus.CREATED).body(servicio.registrarGrupoCompleto(request));
    }
}

