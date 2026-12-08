package org.idat.proyecto_inche.mongodb.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class AlumnoResultDTO
{
    private String nombreLista;
    private List<AlumnoDTO> alumnos;

    //@NoArgsConstructor
    public AlumnoResultDTO() {
    }
    //@AllArgsConstructor
    public AlumnoResultDTO(List<AlumnoDTO> alumnosNoModificados, String alumnosNoModificados1) {
        this.alumnos = alumnosNoModificados;
        this.nombreLista = alumnosNoModificados1;
    }
}
