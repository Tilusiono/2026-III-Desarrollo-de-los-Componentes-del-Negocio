package org.idat.proyecto_inche.sqlserver.mapper;

import org.idat.proyecto_inche.sqlserver.dto.request.AsistenciaRequest;
import org.idat.proyecto_inche.sqlserver.dto.response.AsistenciaResultDTO;
import org.idat.proyecto_inche.sqlserver.modelo.Asistencia;

public class AsistenciaMapper {

    public static Asistencia convertirRequestAClase(AsistenciaRequest request) {
        Asistencia a = new Asistencia();
        a.setAlumnoId(request.alumnoId());
        a.setFecha(request.fecha());
        a.setPresente(request.presente());
        return a;
    }

    public static AsistenciaResultDTO convertirClaseAResultDTO(Asistencia asistencia) {
        AsistenciaResultDTO d = new AsistenciaResultDTO();
        d.setId(asistencia.getId());
        d.setAlumnoId(asistencia.getAlumnoId());
        d.setFecha(asistencia.getFecha());
        d.setPresente(asistencia.getPresente());
        return d;
    }
}
