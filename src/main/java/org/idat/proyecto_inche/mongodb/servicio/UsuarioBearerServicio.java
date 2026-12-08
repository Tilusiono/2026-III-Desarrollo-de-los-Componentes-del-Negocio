package org.idat.proyecto_inche.mongodb.servicio;

import lombok.RequiredArgsConstructor;
import org.idat.proyecto_inche.mongodb.dto.request.LoginBearerRequest;
import org.idat.proyecto_inche.mongodb.dto.request.UsuarioBearerRequest;
import org.idat.proyecto_inche.mongodb.dto.response.TokenBearerResultDTO;
import org.idat.proyecto_inche.mongodb.dto.response.UsuarioBearerResultDTO;
import org.idat.proyecto_inche.mongodb.mapper.UsuarioBearerMapper;
import org.idat.proyecto_inche.mongodb.modelo.UsuarioBearer;
import org.idat.proyecto_inche.mongodb.repositorio.UsuarioBearerRepositorio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.net.URI;

@Service
//@RequiredArgsConstructor
public class UsuarioBearerServicio {

    private final UsuarioBearerRepositorio repositorio;
    private final PasswordEncoder passwordEncoder;
    private final TokenBearerServicio tokenServicio;

    public UsuarioBearerServicio(UsuarioBearerRepositorio repositorio,
                                 PasswordEncoder passwordEncoder,
                                 TokenBearerServicio tokenServicio) {
        this.repositorio = repositorio;
        this.passwordEncoder = passwordEncoder;
        this.tokenServicio = tokenServicio;
    }

    public ResponseEntity<UsuarioBearerResultDTO> registrar(UsuarioBearerRequest request) {
        if (repositorio.existsByUsername(request.username())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        UsuarioBearer usuario = UsuarioBearerMapper.convertirRequestAClase(request);
        usuario.setPassword(passwordEncoder.encode(request.password()));
        UsuarioBearer guardado = repositorio.save(usuario);
        return ResponseEntity.created(URI.create("/api/bearer/perfil"))
                .body(UsuarioBearerMapper.convertirClaseAResultDTO(guardado));
    }

    public ResponseEntity<TokenBearerResultDTO> login(LoginBearerRequest request) {
        UsuarioBearer usuario = repositorio.findByUsername(request.username()).orElse(null);
        // Mismo 401 si el usuario no existe o la clave falla: no revelamos cual de los dos.
        if (usuario == null || !usuario.getActivo()
                || !passwordEncoder.matches(request.password(), usuario.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        TokenBearerResultDTO resultado = new TokenBearerResultDTO();
        resultado.setToken(tokenServicio.crearToken(usuario.getUsername()));
        resultado.setExpiraEnHoras(tokenServicio.getExpiracionHoras());
        return ResponseEntity.ok(resultado);
    }

    public ResponseEntity<Void> logout(String cabeceraAuthorization) {
        if (cabeceraAuthorization != null && cabeceraAuthorization.startsWith("Bearer ")) {
            tokenServicio.revocar(cabeceraAuthorization.substring(7));
        }
        return ResponseEntity.noContent().build();
    }

    public ResponseEntity<UsuarioBearerResultDTO> perfil(String username) {
        return repositorio.findByUsername(username)
                .map(u -> ResponseEntity.ok(UsuarioBearerMapper.convertirClaseAResultDTO(u)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}