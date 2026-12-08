package org.idat.proyecto_inche.sqlserver.controlador;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.idat.proyecto_inche.sqlserver.dto.request.LoginJwtRequest;
import org.idat.proyecto_inche.sqlserver.dto.request.UsuarioJwtRequest;
import org.idat.proyecto_inche.sqlserver.dto.response.TokenJwtResultDTO;
import org.idat.proyecto_inche.sqlserver.dto.response.UsuarioJwtResultDTO;
import org.idat.proyecto_inche.sqlserver.servicio.UsuarioJwtServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jwt")
@Tag(name = "Auth JWT", description = "Registro, login y perfil con JWT (SQL Server)")
public class UsuarioJwtControlador {

    private final UsuarioJwtServicio servicio;

    public UsuarioJwtControlador(UsuarioJwtServicio servicio) {
        this.servicio = servicio;
    }

    @Operation(summary = "Registrar usuario", description = "Crea un usuario (clave encriptada con BCrypt)")
    @PostMapping("/registro")
    public ResponseEntity<UsuarioJwtResultDTO> registrar(@Valid @RequestBody UsuarioJwtRequest request) {
        return servicio.registrar(request);
    }

    @Operation(summary = "Login", description = "Devuelve un JWT si usuario y clave son correctos")
    @PostMapping("/login")
    public ResponseEntity<TokenJwtResultDTO> login(@Valid @RequestBody LoginJwtRequest request) {
        return servicio.login(request);
    }

    @Operation(summary = "Perfil", description = "Devuelve el usuario dueno del token enviado")
    @GetMapping("/perfil")
    public ResponseEntity<UsuarioJwtResultDTO> perfil(Authentication authentication) {
        return servicio.perfil(authentication.getName());
    }
}
