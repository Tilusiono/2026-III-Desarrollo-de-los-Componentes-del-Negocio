package org.idat.proyecto_inche.mongodb.dto.response;

//  import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.idat.proyecto_inche.mongodb.modelo.Categoria;
import org.idat.proyecto_inche.mongodb.modelo.Estado;


@Setter
@Getter
public class AlumnoDTO {

    private String dni;
    private String Nombre_Alumno;
    private String Apellido_Paterno;
    private String Apellido_Materno;
    private Double NotaParcial;
    private Double NotaFinal;

    //@Enumerated(EnumType.STRING)
    private Categoria categoria;
    private Integer idCategoria;
    private String descripcionCategoria;

    //@Enumerated(EnumType.STRING)
    private Estado estado;
}
