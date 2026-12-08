package org.idat.proyecto_inche.mysql.mapper;

import org.idat.proyecto_inche.mysql.dto.request.CursoRequest;
import org.idat.proyecto_inche.mysql.dto.response.CursoResultDTO;
import org.idat.proyecto_inche.mysql.modelo.Curso;

public class CursoMapper {

    public static Curso convertirRequestAClase(CursoRequest request) {
        Curso c = new Curso();
        c.setNombre(request.nombre());
        c.setCreditos(request.creditos());
        return c;
    }

    public static CursoResultDTO convertirClaseAResultDTO(Curso curso) {
        CursoResultDTO d = new CursoResultDTO();
        d.setId(curso.getId());
        d.setNombre(curso.getNombre());
        d.setCreditos(curso.getCreditos());
        return d;
    }
}
