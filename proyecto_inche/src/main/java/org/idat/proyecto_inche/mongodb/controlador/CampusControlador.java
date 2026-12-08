package org.idat.proyecto_inche.mongodb.controlador;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.websocket.server.PathParam;
import org.idat.proyecto_inche.mongodb.modelo.Campus;
import org.idat.proyecto_inche.mongodb.servicio.CampusServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/campus")
@Tag(name = "Campus", description = "Operaciones para gestionar los campus")
public class CampusControlador {

    @Autowired
    private CampusServicio servicio;

    @Operation(
            summary = "Listar campus",
            description = "Obtiene todos los campus registrados"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de campus obtenida"),
            @ApiResponse(
                    responseCode = "204",
                    description = "No hay campus registrados",
                    content = @Content
            )
    })
    @GetMapping
    public ResponseEntity<List<Campus>> listarCampus() {
        return servicio.obtenerCampuses();
    }

    @GetMapping("/filtrar")
    public ResponseEntity<List<Campus>> filtrarCampus( @PathParam("letra") String letra) {
        return servicio.filtrar(letra);
    }


    @Operation(
            summary = "Buscar campus por ID",
            description = "Obtiene un campus mediante su identificador"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Campus encontrado"),
            @ApiResponse(
                    responseCode = "404",
                    description = "Campus no encontrado",
                    content = @Content
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<Campus> listarPorId(@PathVariable("id") String id) {
        return servicio.obtenerCampus(id);
    }
    @Operation(
            summary = "Registrar campus",
            description = "Registra un nuevo campus"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Campus registrado"),
            @ApiResponse(
                    responseCode = "400",
                    description = "Solicitud inválida",
                    content = @Content
            )
    })
    @PostMapping
    public ResponseEntity<Campus> crearCampus(@RequestBody Campus campus) {
        return servicio.registrarCampus(campus);
    }
    @Operation(
            summary = "Actualizar campus",
            description = "Actualiza los datos del campus indicado"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Campus actualizado"),
            @ApiResponse(
                    responseCode = "404",
                    description = "Campus no encontrado",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Solicitud inválida",
                    content = @Content
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<Campus> actualizarCampus(@PathVariable("id") String id,@RequestBody Campus campus) {
        return servicio.actualizarCampus(id,campus);
    }
    @Operation(
            summary = "Eliminar campus",
            description = "Elimina el campus indicado"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Campus eliminado",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Campus no encontrado",
                    content = @Content
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCampus(@PathVariable("id") String id) {
        return  servicio.eliminarCampus(id);
    }
}
