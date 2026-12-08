package org.idat.proyecto_inche.mongodb.servicio;
import org.idat.proyecto_inche.mongodb.modelo.TokenBearer;
import org.idat.proyecto_inche.mongodb.repositorio.TokenBearerRepositorio;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import java.util.HexFormat;
import java.util.Optional;

@Service
public class TokenBearerServicio {

    private static final SecureRandom ALEATORIO = new SecureRandom();

    private final TokenBearerRepositorio repositorio;
    private final long expiracionHoras;

    public TokenBearerServicio(TokenBearerRepositorio repositorio,
                               @Value("${bearer.expiracion-horas}") long expiracionHoras) {
        this.repositorio = repositorio;
        this.expiracionHoras = expiracionHoras;
    }

    public long getExpiracionHoras() {
        return expiracionHoras;
    }

    // Devuelve el token en claro UNA vez. En la base solo queda su huella.
    public String crearToken(String username) {
        byte[] bytes = new byte[32];
        ALEATORIO.nextBytes(bytes);
        String token = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);

        TokenBearer t = new TokenBearer();
        t.setTokenHash(huella(token));
        t.setUsername(username);
        t.setExpiraEn(Instant.now().plusSeconds(expiracionHoras * 3600));
        repositorio.save(t);
        return token;
    }

    // Devuelve el username dueno del token, o vacio si no existe o vencio.
    public Optional<String> validar(String token) {
        // token invalido
        Optional<TokenBearer> guardado = repositorio.findByTokenHash(huella(token));
        if (guardado.isEmpty()) {
            return Optional.empty();
        }
        // expiracion
        if (guardado.get().getExpiraEn().isBefore(Instant.now())) {
            repositorio.deleteByTokenHash(huella(token)); // limpieza del vencido
            return Optional.empty();
        }
        return Optional.of(guardado.get().getUsername());
    }

    public void revocar(String token) {
        repositorio.deleteByTokenHash(huella(token));
    }

    private String huella(String token) {
        try {
            MessageDigest sha = MessageDigest.getInstance("SHA-256");
            return HexFormat.of().formatHex(sha.digest(token.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 no disponible", e);
        }
    }
}