package org.idat.proyecto_inche.mongodb.mapper;

import org.idat.proyecto_inche.mongodb.dto.response.CampusResultDTO;
import org.idat.proyecto_inche.mongodb.dto.request.DocenteRequest;
import org.idat.proyecto_inche.mongodb.dto.response.DocenteResultDTO;
import org.idat.proyecto_inche.mongodb.modelo.Docente;

public class DocenteMapper {


    public static Docente ConvetirRecordaClase(DocenteRequest docente) {
        Docente d = new Docente();
        d.setApellidos(docente.apellidos());
        d.setNombres(docente.nombres());
        d.setFechaNacimiento(docente.fechaNacimiento());
        d.setSexoDocente(docente.sexoDocente());
        d.setCampusId(docente.CampusId());
        return d;
    }

    public static DocenteResultDTO ConvertirClaseaResultDTO(Docente docente) {
        DocenteResultDTO d = new DocenteResultDTO();

        d.setEdad(docente.obtenerEdad());
        d.setNombreCompleto(docente.getNombreCompleto());
        d.setSexo(docente.obtenerSexoPersonalizado());

        CampusResultDTO c = new CampusResultDTO();
        c.setDescripcion(docente.getCampusId().getDescripcion().toUpperCase());
        c.setNombre(docente.getCampusId().getNombre().toUpperCase());
        d.setCampus(c);
        return d;
    }


}
