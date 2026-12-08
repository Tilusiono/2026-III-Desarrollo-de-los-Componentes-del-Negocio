package org.idat.proyecto_inche.mysql.modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "detalle_grupo")
public class DetalleGrupo {
    @Id
    @Column(name = "grupo_id")
    private Long grupoId;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId
    @JoinColumn(name = "grupo_id")
    private Grupo grupo;

    @Column(nullable = false, length = 20)
    private String periodo;

    @Column(nullable = false)
    private Integer vacantes;

    @Column(length = 500)
    private String observaciones;
}
