package org.idat.proyecto_inche.sqlserver.controlador;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.idat.proyecto_inche.sqlserver.dto.request.AsistenciaRequest;
import org.idat.proyecto_inche.sqlserver.dto.response.AsistenciaResultDTO;
import org.idat.proyecto_inche.sqlserver.servicio.AsistenciaServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/asistencias")
@Tag(name = "Asistencias", description = "Operaciones para gestionar las asistencias (SQL Server)")
public class AsistenciaControlador {

    private final AsistenciaServicio servicio;

    public AsistenciaControlador(AsistenciaServicio servicio) {
        this.servicio = servicio;
    }

    @Operation(summary = "Listar asistencias", description = "Obtiene todas las asistencias registradas")
    @GetMapping
    public ResponseEntity<List<AsistenciaResultDTO>> listarAsistencias() {
        return servicio.obtenerAsistencias();
    }

    @Operation(summary = "Buscar asistencia por ID", description = "Obtiene una asistencia mediante su identificador")
    @GetMapping("/{id}")
    public ResponseEntity<AsistenciaResultDTO> listarPorId(@PathVariable("id") Long id) {
        return servicio.obtenerAsistencia(id);
    }

    @Operation(summary = "Registrar asistencia", description = "Registra una nueva asistencia")
    @PostMapping
    public ResponseEntity<AsistenciaResultDTO> crearAsistencia(@Valid @RequestBody AsistenciaRequest request) {
        return servicio.registrarAsistencia(request);
    }

    @Operation(summary = "Actualizar asistencia", description = "Actualiza los datos de la asistencia indicada")
    @PutMapping("/{id}")
    public ResponseEntity<AsistenciaResultDTO> actualizarAsistencia(@PathVariable("id") Long id,
                                                                    @Valid @RequestBody AsistenciaRequest request) {
        return servicio.actualizarAsistencia(id, request);
    }

    @Operation(summary = "Eliminar asistencia", description = "Elimina la asistencia indicada")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAsistencia(@PathVariable("id") Long id) {
        return servicio.eliminarAsistencia(id);
    }
}
