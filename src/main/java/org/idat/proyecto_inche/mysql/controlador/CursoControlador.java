package org.idat.proyecto_inche.mysql.controlador;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.idat.proyecto_inche.mysql.dto.request.CursoRequest;
import org.idat.proyecto_inche.mysql.dto.response.CursoResultDTO;
import org.idat.proyecto_inche.mysql.dto.response.CursoResultwithExchangeRateDTO;
import org.idat.proyecto_inche.mysql.dto.response.TipoCambioApiResponse;
import org.idat.proyecto_inche.mysql.modelo.Moneda;
import org.idat.proyecto_inche.mysql.servicio.CursoServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
@PreAuthorize("ROLE_USER")
@Tag(name = "Cursos", description = "Operaciones para gestionar los cursos (MySQL)")
public class CursoControlador {

    private final CursoServicio servicio;

    public CursoControlador(CursoServicio servicio) {
        this.servicio = servicio;
    }

    @Operation(summary = "Listar cursos", description = "Obtiene todos los cursos registrados")
    @GetMapping
    public ResponseEntity<List<CursoResultDTO>> listarCursos() {
        return servicio.obtenerCursos();
    }



    @GetMapping("/tipocambio")
    public Mono<List<CursoResultwithExchangeRateDTO>> listarTodos(
            @RequestParam(defaultValue = "PEN") Moneda monedaDestino) {

        return servicio.obtenerCursos2(monedaDestino);
    }



    @GetMapping("/{origen}/{destino}/v1")
    public Mono<TipoCambioApiResponse> obtenerTipoCambio(@PathVariable("origen") Moneda origen, @PathVariable("destino") Moneda destino){
        return servicio.obtenerTipoCambio(origen,destino);
    }

    @GetMapping("/{origen}/{destino}/v2")
    public TipoCambioApiResponse obtenerTipoCambio2(@PathVariable("origen") Moneda origen, @PathVariable("destino") Moneda destino){
        return servicio.obtenerTipoCambioSincrono(origen,destino);
    }

    @Operation(summary = "Buscar curso por ID", description = "Obtiene un curso mediante su identificador")
    @GetMapping("/{id}")
    public ResponseEntity<CursoResultDTO> listarPorId(@PathVariable("id") Long id) {
        return servicio.obtenerCurso(id);
    }

    @Operation(summary = "Registrar curso", description = "Registra un nuevo curso")
    @PostMapping
    public ResponseEntity<CursoResultDTO> crearCurso(@Valid @RequestBody CursoRequest request) {
        return servicio.registrarCurso(request);
    }

    @Operation(summary = "Actualizar curso", description = "Actualiza los datos del curso indicado")
    @PutMapping("/{id}")
    public ResponseEntity<CursoResultDTO> actualizarCurso(@PathVariable("id") Long id,
                                                          @Valid @RequestBody CursoRequest request) {
        return servicio.actualizarCurso(id, request);
    }

    @Operation(summary = "Eliminar curso", description = "Elimina el curso indicado")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCurso(@PathVariable("id") Long id) {
        return servicio.eliminarCurso(id);
    }
}
