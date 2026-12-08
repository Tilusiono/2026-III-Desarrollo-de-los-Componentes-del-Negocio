package org.idat.proyecto_inche;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class ProyectoIncheApplication {

    @Value("${server.port:8080}")
    private String puerto;

    public static void main(String[] args) {
        SpringApplication.run(ProyectoIncheApplication.class, args);
    }
    @EventListener(ApplicationReadyEvent.class)

    public void mostrarSwagger() {

        System.out.println("---------------------------------------------");
        System.out.println("       APLICACION INICIADA CORRECTAMENTE");
        System.out.println("---------------------------------------------");
        System.out.println(" Swagger UI: http://localhost:" + puerto + "/swagger-ui/index.html");
        System.out.println(" Swagger UI: http://localhost:" + puerto + "/swagger-ui.html");
        System.out.println(" OpenAPI:    http://localhost:" + puerto + "/v3/api-docs");
        System.out.println("---------------------------------------------");
    }
}
