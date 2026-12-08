package org.idat.proyecto_inche.mongodb.modelo;

//  import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Setter
@Getter
//@Entity
//@Table(name="profesor")
@Document(collection = "Docente")
public class Docente {

    @Id
   // @GeneratedValue(strategy= GenerationType.IDENTITY)
    private String id;
    private String nombres;
    private String apellidos;
   // @Column(name="fecha_nacimiento")
    private LocalDate fechaNacimiento;

    //@Enumerated(EnumType.STRING)
   // @Column(name="sexo_docente")
    private Sexo sexoDocente;
    //1-1 1-N N-N
   // @ManyToOne
   // @JoinColumn(name="campus_id")
    private Campus CampusId;

    public String getNombreCompleto() {
        return nombres+ " " +apellidos;
        //editado
    }
    
    public Integer obtenerEdad() {
        return LocalDate.now().getYear() -  fechaNacimiento.getYear();
    }

    public String obtenerSexoPersonalizado() {
        switch (sexoDocente) {
            case MASCULINO:
                return "M";
            case FEMENINO:
                return "F";
            default:
                throw new IllegalArgumentException("Sexo no soportado: " + sexoDocente);
        }
    }
}
