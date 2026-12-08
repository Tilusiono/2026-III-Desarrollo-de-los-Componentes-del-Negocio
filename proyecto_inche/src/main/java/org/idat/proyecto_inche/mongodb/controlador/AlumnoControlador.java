package org.idat.proyecto_inche.mongodb.controlador;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.idat.proyecto_inche.mongodb.dto.response.AlumnoDTO;
import org.idat.proyecto_inche.mongodb.dto.response.NotasDTO;
import org.idat.proyecto_inche.mongodb.modelo.Alumno;
import org.idat.proyecto_inche.mongodb.dto.response.DocenteResultDTO;
import org.idat.proyecto_inche.mongodb.modelo.Estado;
import org.idat.proyecto_inche.mongodb.servicio.AlumnoServicio;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/alumnos")
@Tag(name = "Alumnos", description = "Gestión de alumnos")
public class AlumnoControlador {

    @Autowired
    private AlumnoServicio servicio;

    @Operation(
            summary = "Listar alumnos",
            description = "Devuelve todos los alumnos registrados."
    )
    @GetMapping
    public List<Alumno> listar() {
        return servicio.listarAlumnos();
    }

    @Operation(
            summary = "Buscar alumno por ID",
            description = "Consulta un alumno mediante su identificador."
    )
    @GetMapping("/{id}")
    public Optional<Alumno> listarPorId(
            @Parameter(description = "ID del alumno", example = "1")
            @PathVariable("id") String id) {

        return servicio.listarAlumno(id);
    }




    @Operation(
            summary = "Registrar alumno",
            description = "Registra un alumno y devuelve su ID."
    )
    @PostMapping
    public String crear(@RequestBody Alumno alumno) {
        return servicio.registrarAlumno(alumno);
    }

    @Operation(
            summary = "Actualizar alumno",
            description = "Actualiza los datos editables del alumno indicado."
    )
    @PutMapping("/{id}")
    public Alumno modificar(
            @Parameter(description = "ID del alumno", example = "1")
            @PathVariable("id") String id,
            @RequestBody Alumno alumno) {

        return servicio.actualizarAlumno(id, alumno);
    }

    @Operation(
            summary = "Reiniciar notas",
            description = """
            Establece las notas parcial y final en cero para los alumnos
            cuyo estado sea distinto de ACTIVO. Devuelve las listas
            de alumnos modificados y no modificados.
            """
    )
    @PatchMapping("/reinicio-notas")
    public List<DocenteResultDTO> reiniciarNotas() {
        return servicio.reiniciarNotas();
    }

    @Operation(
            summary = "Eliminar alumno",
            description = "Elimina el alumno correspondiente al ID."
    )
    @DeleteMapping("/{id}")
    public void eliminar(
            @Parameter(description = "ID del alumno", example = "1")
            @PathVariable("id") String id) {

        servicio.eliminarAlumno(id);
    }

    @Operation(summary = "Consultar métodos de la ruta principal")
    @RequestMapping(method = RequestMethod.OPTIONS)
    public ResponseEntity<Void> opciones() {
        return ResponseEntity.ok()
                .allow(
                        HttpMethod.GET,
                        HttpMethod.POST,
                        HttpMethod.HEAD,
                        HttpMethod.OPTIONS
                )
                .build();
    }

    @Operation(summary = "Consultar métodos de la ruta por ID")
    @RequestMapping(value = "/{id}", method = RequestMethod.OPTIONS)
    public ResponseEntity<Void> opcionesPorId() {
        return ResponseEntity.ok()
                .allow(
                        HttpMethod.GET,
                        HttpMethod.PUT,
                        HttpMethod.DELETE,
                        HttpMethod.HEAD,
                        HttpMethod.OPTIONS
                )
                .build();
    }

    @Operation(
            summary = "Verificar existencia de alumno",
            description = "Devuelve 200 si existe o 404 si no existe, sin Body."
    )
    @RequestMapping(value = "/{id}", method = RequestMethod.HEAD)
    public ResponseEntity<Void> validarAlumno(
            @Parameter(description = "ID del alumno", example = "1")
            @PathVariable("id") String id) {

        if (servicio.listarAlumno(id).isPresent()) {
            return ResponseEntity.ok().build();
        }

        return ResponseEntity.notFound().build();
    }

    @Operation(
            summary = "Buscar alumnos por filtros",
            description = "Filtra alumnos por categoría, estado y notas."
    )
    @GetMapping("/buscar")
    public Optional<List<AlumnoDTO>> buscar(
            @Parameter(description = "Código de categoría", example = "1")
            @RequestParam("categoria") Integer categoria,

            @Parameter(description = "Estado del alumno", example = "ACTIVO")
            @RequestParam("estado") Estado estado,

            @ParameterObject @ModelAttribute NotasDTO notas) {

        return servicio.buscarPorCategoriaPorEstado(
                categoria,
                estado,
                notas
        );
    }
}