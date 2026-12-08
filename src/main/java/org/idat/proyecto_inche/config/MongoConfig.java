package org.idat.proyecto_inche.config;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoRepositories(
        basePackages = "org.idat.proyecto_inche.mongodb.repositorio"
)
public class MongoConfig {
}
