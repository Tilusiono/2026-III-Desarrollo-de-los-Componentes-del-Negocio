package org.idat.proyecto_inche.sqlserver.mapper;

import org.idat.proyecto_inche.sqlserver.dto.request.UsuarioJwtRequest;
import org.idat.proyecto_inche.sqlserver.dto.response.UsuarioJwtResultDTO;
import org.idat.proyecto_inche.sqlserver.modelo.UsuarioJwt;

public class UsuarioJwtMapper {

    public static UsuarioJwt convertirRequestAClase(UsuarioJwtRequest request) {
        UsuarioJwt u = new UsuarioJwt();
        u.setUsername(request.username());
        u.setRol(request.rol() == null ? "USER" : request.rol());
        return u;
    }

    public static UsuarioJwtResultDTO convertirClaseAResultDTO(UsuarioJwt usuario) {
        UsuarioJwtResultDTO d = new UsuarioJwtResultDTO();
        d.setId(usuario.getId());
        d.setUsername(usuario.getUsername());
        d.setRol(usuario.getRol());
        return d;
    }
}
