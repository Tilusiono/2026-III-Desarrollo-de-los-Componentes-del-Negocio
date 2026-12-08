package org.idat.proyecto_inche.mysql.servicio;

import org.idat.proyecto_inche.api.frankfurter.TipoCambioWebClient;
import org.idat.proyecto_inche.mysql.dto.response.CursoResultwithExchangeRateDTO;
import org.idat.proyecto_inche.mysql.dto.response.TipoCambioApiResponse;
import org.idat.proyecto_inche.mysql.dto.request.CursoRequest;
import org.idat.proyecto_inche.mysql.dto.response.CursoResultDTO;
import org.idat.proyecto_inche.mysql.mapper.CursoMapper;
import org.idat.proyecto_inche.mysql.modelo.Curso;
import org.idat.proyecto_inche.mysql.modelo.Moneda;
import org.idat.proyecto_inche.mysql.repositorio.CursoRepositorio;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URI;
import java.util.List;
import java.util.Map;

@Service
public class CursoServicio {

    private final CursoRepositorio repository;
    private final TipoCambioWebClient apiExterna;

    public CursoServicio(CursoRepositorio repository,TipoCambioWebClient apiExterna) {
        this.repository = repository;
        this.apiExterna=apiExterna;
    }



    public ResponseEntity<List<CursoResultDTO>> obtenerCursos() {
        List<CursoResultDTO> cursos = repository.findAll().stream()
                .map(CursoMapper::convertirClaseAResultDTO).toList();
        if (cursos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(cursos);
    }







    public ResponseEntity<CursoResultDTO> obtenerCurso(Long id) {
        return repository.findById(id)
                .map(c -> ResponseEntity.ok(CursoMapper.convertirClaseAResultDTO(c)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    public ResponseEntity<CursoResultDTO> registrarCurso(CursoRequest request) {
        Curso guardado = repository.save(CursoMapper.convertirRequestAClase(request));
        return ResponseEntity.created(URI.create("/api/cursos/" + guardado.getId()))
                .body(CursoMapper.convertirClaseAResultDTO(guardado));
    }

    public ResponseEntity<CursoResultDTO> actualizarCurso(Long id, CursoRequest request) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        Curso curso = CursoMapper.convertirRequestAClase(request);
        curso.setId(id);
        return ResponseEntity.ok(CursoMapper.convertirClaseAResultDTO(repository.save(curso)));
    }

    public ResponseEntity<Void> eliminarCurso(Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }


    public Mono<List<CursoResultwithExchangeRateDTO>> obtenerCursos2(Moneda monedaDestino) {

        List<Curso> cursos=repository.findAll();
        return Flux.fromIterable(cursos)
                .map(Curso::getMoneda).distinct()
                .filter(moneda-> moneda!=monedaDestino)
                .flatMap(moneda ->
                        obtenerTipoCambio(moneda,monedaDestino)
                        .map(tipoCambio ->
                                Map.entry(moneda,tipoCambio.rate())
                        )
                )
                .collectMap(Map.Entry::getKey,Map.Entry::getValue)
                .map( tiposCambio -> cursos.stream()
                        .map(curso -> convertir(curso,monedaDestino,tiposCambio))
                        .toList()
                );

    }

    public TipoCambioApiResponse obtenerTipoCambioSincrono(Moneda origen, Moneda destino){
        return apiExterna.consultarSincrono(origen,destino);
    }

    public Mono<TipoCambioApiResponse> obtenerTipoCambio(Moneda origen, Moneda destino){
        return apiExterna.consultar(origen,destino);
    }


    private CursoResultwithExchangeRateDTO convertir(
            Curso curso,
            Moneda monedaDestino,
            Map<Moneda, BigDecimal> tiposCambio) {

        boolean mismaMoneda = curso.getMoneda() == monedaDestino;

        BigDecimal precioConvertido = mismaMoneda
                ? curso.getPrecio()
                : curso.getPrecio()
                .multiply(tiposCambio.get(curso.getMoneda()))
                .setScale(2, RoundingMode.HALF_UP);

        return new CursoResultwithExchangeRateDTO(
                curso.getId(),
                curso.getNombre(),
                curso.getCreditos(),
                curso.getPrecio(),
                precioConvertido,
                curso.getMoneda(),
                monedaDestino
        );
    }
}
