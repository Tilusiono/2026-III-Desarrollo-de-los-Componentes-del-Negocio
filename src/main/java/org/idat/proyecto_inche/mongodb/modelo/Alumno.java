package org.idat.proyecto_inche.mongodb.modelo;


////  import jakarta.persistence.*;
//  import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Setter
@Getter
//@Entity
//@Table(name="alumno")
@Document(collection = "Alumno")
public class Alumno {

    // camelCase - snake_case
    @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;
    private String dni;
    private String nombre;
   //// @Column(name = "apellido_paterno")
    private String apellidoPaterno; //apellido_paterno
   // @Column(name = "apellidoMaterno")
    private String apeMaterno;//apellido_materno
   // @Column(insertable = false)
    private String email;
   // @Column(name = "nota_parcial")
    private Double NP; //nota_parcial
   // @Column(name = "notaFinal")
    private Double NF;
   // @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;//fecha_nacimiento
   // @Column(name = "fechaRegistro",updatable = false,insertable = false)
    private LocalDateTime fRegistro;//f_registro
    private Integer categoria;

    //@Enumerated(EnumType.STRING)
    private Estado estado;

   //  @PrePersist
    private void AsigarNotasPorDefecto(){
        if(NP==null){
            NP=0.0;
        }
        if(NF==null){
            NF=0.0;
        }
    }

    // @Transient
    private int contador;
}
