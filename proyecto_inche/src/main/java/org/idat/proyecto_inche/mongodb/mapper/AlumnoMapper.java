package org.idat.proyecto_inche.mongodb.mapper;

import org.idat.proyecto_inche.mongodb.modelo.Alumno;
import org.idat.proyecto_inche.mongodb.dto.response.AlumnoDTO;
import org.idat.proyecto_inche.mongodb.modelo.Categoria;

public class AlumnoMapper {

    public static AlumnoDTO toDto(Alumno alumno) {
        AlumnoDTO alumnoDTO = new AlumnoDTO();
        alumnoDTO.setDni(alumno.getDni());
        alumnoDTO.setNombre_Alumno(alumno.getNombre());
        alumnoDTO.setApellido_Paterno(alumno.getApellidoPaterno());
        alumnoDTO.setApellido_Materno(alumno.getApeMaterno());
        alumnoDTO.setNotaFinal(alumno.getNF());
        alumnoDTO.setNotaParcial(alumno.getNP());
        alumnoDTO.setEstado(alumno.getEstado());

        Categoria cat =Categoria.getCategoria(alumno.getCategoria());
        if(cat!=null){
            alumnoDTO.setCategoria(cat);
            alumnoDTO.setIdCategoria(cat.getCodigo());
            alumnoDTO.setDescripcionCategoria(cat.getDescripcion());
        }

        return alumnoDTO;
    }

}
