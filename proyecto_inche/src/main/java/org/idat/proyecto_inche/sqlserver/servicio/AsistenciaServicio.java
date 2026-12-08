package org.idat.proyecto_inche.sqlserver.servicio;

import org.idat.proyecto_inche.sqlserver.dto.request.AsistenciaRequest;
import org.idat.proyecto_inche.sqlserver.dto.response.AsistenciaResultDTO;
import org.idat.proyecto_inche.sqlserver.mapper.AsistenciaMapper;
import org.idat.proyecto_inche.sqlserver.modelo.Asistencia;
import org.idat.proyecto_inche.sqlserver.repositorio.AsistenciaRepositorio;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.util.List;

@Service
public class AsistenciaServicio {

    private final AsistenciaRepositorio repository;

    public AsistenciaServicio(AsistenciaRepositorio repository) {
        this.repository = repository;
    }

    public ResponseEntity<List<AsistenciaResultDTO>> obtenerAsistencias() {
        List<AsistenciaResultDTO> lista = repository.findAll().stream()
                .map(AsistenciaMapper::convertirClaseAResultDTO).toList();
        if (lista.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(lista);
    }

    public ResponseEntity<AsistenciaResultDTO> obtenerAsistencia(Long id) {
        return repository.findById(id)
                .map(a -> ResponseEntity.ok(AsistenciaMapper.convertirClaseAResultDTO(a)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    public ResponseEntity<AsistenciaResultDTO> registrarAsistencia(AsistenciaRequest request) {
        Asistencia guardada = repository.save(AsistenciaMapper.convertirRequestAClase(request));
        return ResponseEntity.created(URI.create("/api/asistencias/" + guardada.getId()))
                .body(AsistenciaMapper.convertirClaseAResultDTO(guardada));
    }

    public ResponseEntity<AsistenciaResultDTO> actualizarAsistencia(Long id, AsistenciaRequest request) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        Asistencia asistencia = AsistenciaMapper.convertirRequestAClase(request);
        asistencia.setId(id);
        return ResponseEntity.ok(AsistenciaMapper.convertirClaseAResultDTO(repository.save(asistencia)));
    }

    public ResponseEntity<Void> eliminarAsistencia(Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
