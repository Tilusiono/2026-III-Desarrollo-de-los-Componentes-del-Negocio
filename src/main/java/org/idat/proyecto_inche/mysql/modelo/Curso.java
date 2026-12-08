package org.idat.proyecto_inche.mysql.modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "curso")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    private BigDecimal precio;

    @Enumerated(EnumType.STRING)
    private Moneda moneda;

    private Integer creditos;
}
