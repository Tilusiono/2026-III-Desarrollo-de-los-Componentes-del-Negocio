package org.idat.proyecto_inche.sqlserver.servicio;

import org.idat.proyecto_inche.sqlserver.dto.request.LoginJwtRequest;
import org.idat.proyecto_inche.sqlserver.dto.request.UsuarioJwtRequest;
import org.idat.proyecto_inche.sqlserver.dto.response.TokenJwtResultDTO;
import org.idat.proyecto_inche.sqlserver.dto.response.UsuarioJwtResultDTO;
import org.idat.proyecto_inche.sqlserver.mapper.UsuarioJwtMapper;
import org.idat.proyecto_inche.sqlserver.modelo.UsuarioJwt;
import org.idat.proyecto_inche.sqlserver.repositorio.UsuarioJwtRepositorio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.net.URI;

@Service
public class UsuarioJwtServicio {

    private final UsuarioJwtRepositorio repositorio;
    private final PasswordEncoder passwordEncoder;
    private final JwtServicio jwtServicio;

    public UsuarioJwtServicio(UsuarioJwtRepositorio repositorio,
                              PasswordEncoder passwordEncoder,
                              JwtServicio jwtServicio) {
        this.repositorio = repositorio;
        this.passwordEncoder = passwordEncoder;
        this.jwtServicio = jwtServicio;
    }

    public ResponseEntity<UsuarioJwtResultDTO> registrar(UsuarioJwtRequest request) {
        if (repositorio.existsByUsername(request.username())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        UsuarioJwt usuario = UsuarioJwtMapper.convertirRequestAClase(request);
        usuario.setPassword(passwordEncoder.encode(request.password()));
        UsuarioJwt guardado = repositorio.save(usuario);
        return ResponseEntity.created(URI.create("/api/jwt/perfil"))
                .body(UsuarioJwtMapper.convertirClaseAResultDTO(guardado));
    }

    public ResponseEntity<TokenJwtResultDTO> login(LoginJwtRequest request) {
        UsuarioJwt usuario = repositorio.findByUsername(request.username()).orElse(null);
        // Mismo 401 si el usuario no existe o la clave falla: no revelamos cual de los dos.
        if (usuario == null || !usuario.getActivo()
                || !passwordEncoder.matches(request.password(), usuario.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        TokenJwtResultDTO resultado = new TokenJwtResultDTO();
        resultado.setToken(jwtServicio.generarToken(usuario.getUsername(), usuario.getRol()));
        resultado.setExpiraEnMs(jwtServicio.getExpiracionMs());
        return ResponseEntity.ok(resultado);
    }

    public ResponseEntity<UsuarioJwtResultDTO> perfil(String username) {
        return repositorio.findByUsername(username)
                .map(u -> ResponseEntity.ok(UsuarioJwtMapper.convertirClaseAResultDTO(u)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
