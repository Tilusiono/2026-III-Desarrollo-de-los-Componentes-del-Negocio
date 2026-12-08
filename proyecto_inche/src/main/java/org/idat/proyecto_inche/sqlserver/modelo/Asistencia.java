package org.idat.proyecto_inche.sqlserver.modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "asistencia_simple")
public class Asistencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "alumno_id", nullable = false)
    private String alumnoId; // _id del alumno en MongoDB

    @Column(nullable = false)
    private LocalDate fecha;

    private Boolean presente;
}
