package org.idat.proyecto_inche.config;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.idat.proyecto_inche.sqlserver.modelo.UsuarioJwt;
import org.idat.proyecto_inche.sqlserver.repositorio.UsuarioJwtRepositorio;
import org.idat.proyecto_inche.sqlserver.servicio.JwtServicio;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

public class JwtFiltro extends OncePerRequestFilter {

    private final JwtServicio jwtServicio;
    private final UsuarioJwtRepositorio repositorio;

    public JwtFiltro(JwtServicio jwtServicio, UsuarioJwtRepositorio repositorio) {
        this.jwtServicio = jwtServicio;
        this.repositorio = repositorio;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain chain) throws ServletException, IOException {

        String cabecera = request.getHeader("Authorization");

        if (cabecera != null && cabecera.startsWith("Bearer ")) {
            try {
                String username = jwtServicio.leerClaims(cabecera.substring(7)).getSubject();

                // Se vuelve a leer el usuario: si lo bloquearon o borraron, el token deja de servir.
                UsuarioJwt usuario = repositorio.findByUsername(username).orElse(null);
                if (usuario != null && usuario.getActivo()) {
                    UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                            usuario.getUsername(), null,
                            List.of(new SimpleGrantedAuthority("ROLE_" + usuario.getRol())));
                    SecurityContextHolder.getContext().setAuthentication(auth);
                }
            } catch (JwtException | IllegalArgumentException e) {
                // Token alterado, vencido o mal formado: se sigue SIN autenticar y la API responde 401.
            }
        }
        chain.doFilter(request, response);
    }
}
