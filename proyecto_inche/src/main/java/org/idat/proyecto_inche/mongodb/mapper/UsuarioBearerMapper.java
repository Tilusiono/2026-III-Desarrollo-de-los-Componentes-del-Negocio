package org.idat.proyecto_inche.mongodb.mapper;

import org.idat.proyecto_inche.mongodb.dto.request.UsuarioBearerRequest;
import org.idat.proyecto_inche.mongodb.dto.response.UsuarioBearerResultDTO;
import org.idat.proyecto_inche.mongodb.modelo.UsuarioBearer;

public class UsuarioBearerMapper {

    // La clave NO se copia aqui: el servicio la encripta antes de guardar.
    public static UsuarioBearer convertirRequestAClase(UsuarioBearerRequest request) {
        UsuarioBearer u = new UsuarioBearer();
        u.setUsername(request.username());
        u.setRol(request.rol() == null ? "USER" : request.rol());
        return u;
    }

    public static UsuarioBearerResultDTO convertirClaseAResultDTO(UsuarioBearer usuario) {
        UsuarioBearerResultDTO d = new UsuarioBearerResultDTO();
        d.setId(usuario.getId());
        d.setUsername(usuario.getUsername());
        d.setRol(usuario.getRol());
        return d;
    }
}