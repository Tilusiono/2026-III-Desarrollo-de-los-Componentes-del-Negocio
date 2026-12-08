package org.idat.proyecto_inche.api.frankfurter;

import org.idat.proyecto_inche.mysql.dto.response.TipoCambioApiResponse;
import org.idat.proyecto_inche.mysql.modelo.Moneda;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.concurrent.TimeoutException;

@Component
public class TipoCambioWebClient {
    private final WebClient webClient;
    private final Duration timeout;

    public TipoCambioWebClient(
            @Qualifier("frankfurterWebClient") WebClient webClient,
            @Value("${app.tipo-cambio.timeout-segundos:5}") long segundos) {

        this.webClient = webClient;
        this.timeout = Duration.ofSeconds(segundos);
    }
    //Modo Asincrono
    public Mono<TipoCambioApiResponse> consultar(Moneda origen , Moneda destino){


        return webClient.get()
                .uri(
                        "/v2/rate/{origen}/{destino}",
                        origen.name(),
                        destino.name()
                )
                .retrieve()
                .onStatus(
                        estado -> estado.is4xxClientError(),
                        respuesta -> Mono.error(
                                new ResponseStatusException(
                                        HttpStatus.BAD_REQUEST,
                                        "Monedas no válidas: "
                                                + origen + " a " + destino
                                )
                        )
                )
                .onStatus(
                        estado -> estado.is5xxServerError(),
                        respuesta -> Mono.error(
                                new ResponseStatusException(
                                        HttpStatus.BAD_GATEWAY,
                                        "El proveedor de tipo de cambio no está disponible"
                                )
                        )
                )
                .bodyToMono(TipoCambioApiResponse.class)
                .switchIfEmpty(Mono.error(
                        new ResponseStatusException(
                                HttpStatus.BAD_GATEWAY,
                                "El proveedor respondió sin contenido"
                        )
                ))
                .timeout(timeout)
                .onErrorMap(
                        TimeoutException.class,
                        error -> new ResponseStatusException(
                                HttpStatus.GATEWAY_TIMEOUT,
                                "Tiempo de espera agotado al consultar el tipo de cambio",
                                error
                        )
                );
    }

    //Modo Sincrono
    public TipoCambioApiResponse consultarSincrono(Moneda origen , Moneda destino){

        return  webClient.get()
                .uri(uriBuilder -> uriBuilder.path("/v2/rates")
                        .queryParam("base", origen.name())
                        .queryParam("quotes", destino.name())
                        .build())
                .retrieve()
                .onStatus(estado -> estado.is4xxClientError(), respuesta -> Mono.error(
                        new ResponseStatusException(HttpStatus.BAD_REQUEST,
                                "Monedas no válidas: " + origen + " a " + destino)))
                .bodyToFlux(TipoCambioApiResponse.class)
                .filter(tasa -> origen.name().equals(tasa.base())
                        && destino.name().equals(tasa.quote())
                        && tasa.rate() != null && tasa.rate().signum() > 0)
                .next()
                .switchIfEmpty(Mono.error(new ResponseStatusException(
                        HttpStatus.BAD_GATEWAY, "El proveedor respondió sin una tasa válida")))
                .timeout(timeout)
                .onErrorMap(TimeoutException.class, error -> new ResponseStatusException(
                        HttpStatus.GATEWAY_TIMEOUT,
                        "Tiempo de espera agotado al consultar el tipo de cambio", error))
                .block();
    }

}
