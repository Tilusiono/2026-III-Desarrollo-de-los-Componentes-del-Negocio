package org.idat.proyecto_inche.mongodb.modelo;


////  import jakarta.persistence.*;
//import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Setter
@Getter
//@Entity
//@Table(name="campus")
@Document(collection ="Campus")
public class Campus {

    @Id
    //@GeneratedValue(strategy= GenerationType.IDENTITY)
    private String id;
    private String nombre;
    private String descripcion;
    private boolean estado;
   // @Column(name = "status_campus")
    private boolean status;

}
