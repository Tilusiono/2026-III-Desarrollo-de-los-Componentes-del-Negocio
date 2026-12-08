package org.idat.proyecto_inche.mongodb.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import org.idat.proyecto_inche.mongodb.modelo.Campus;
import org.idat.proyecto_inche.mongodb.modelo.Sexo;

import java.time.LocalDate;

public record DocenteRequest(

         @NotNull(message = "El nombre es obligatorio")
         String nombres,
         @NotNull(message = "El nombre es obligatorio")
         @Size(max=10,message="El apellido solo admite max 10 caracteres")
         String apellidos,
         @JsonFormat(pattern = "YYYYMMDD")
         LocalDate fechaNacimiento,
         @NotNull(message = "El sexo del docente es obligatorio")
         Sexo sexoDocente,
         @Positive(message = "El ID debe ser mayor a 0 ")
         Campus CampusId
) {
}
