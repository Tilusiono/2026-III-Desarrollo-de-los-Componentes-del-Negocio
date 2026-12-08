package org.idat.proyecto_inche.mongodb.controlador;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.idat.proyecto_inche.mongodb.dto.request.LoginBearerRequest;
import org.idat.proyecto_inche.mongodb.dto.request.UsuarioBearerRequest;
import org.idat.proyecto_inche.mongodb.dto.response.TokenBearerResultDTO;
import org.idat.proyecto_inche.mongodb.dto.response.UsuarioBearerResultDTO;
import org.idat.proyecto_inche.mongodb.servicio.UsuarioBearerServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bearer")
@Tag(name = "Auth Bearer", description = "Registro, login, logout y perfil con Bearer Token (MongoDB)")
public class UsuarioBearerControlador {

    private final UsuarioBearerServicio servicio;

    public UsuarioBearerControlador(UsuarioBearerServicio servicio) {
        this.servicio = servicio;
    }

    @Operation(summary = "Registrar usuario", description = "Crea un usuario (clave encriptada con BCrypt)")
    @PostMapping("/registro")
    public ResponseEntity<UsuarioBearerResultDTO> registrar(@Valid @RequestBody UsuarioBearerRequest request) {
        return servicio.registrar(request);
    }

    @Operation(summary = "Login", description = "Devuelve un Bearer Token si usuario y clave son correctos")
    @PostMapping("/login")
    public ResponseEntity<TokenBearerResultDTO> login(@Valid @RequestBody LoginBearerRequest request) {
        return servicio.login(request);
    }

    @Operation(summary = "Logout", description = "Invalida el token enviado en la cabecera Authorization")
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestHeader(value = "Authorization", required = false) String authorization) {
        return servicio.logout(authorization);
    }

    @Operation(summary = "Perfil", description = "Devuelve el usuario dueno del token enviado")
    @GetMapping("/perfil")
    public ResponseEntity<UsuarioBearerResultDTO> perfil(Authentication authentication) {
        return servicio.perfil(authentication.getName());
    }
}