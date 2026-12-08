package org.idat.proyecto_inche.mongodb.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class DocenteResultDTO
{
    private String NombreCompleto;
    private Integer edad;
    private String sexo; //'F','M'
    private CampusResultDTO campus;
/*
    //@NoArgsConstructor
    public DocenteResultDTO() {
    }
    //@AllArgsConstructor
    public DocenteResultDTO(String NombreCompleto,DateFormat fechaNacimiento,Sexo sexo,Categoria categoria){
        this.NombreCompleto=NombreCompleto;
        this.fechaNacimiento=fechaNacimiento;
        this.sexo=sexo;
        this.categoria=categoria;
    }

 */
}
