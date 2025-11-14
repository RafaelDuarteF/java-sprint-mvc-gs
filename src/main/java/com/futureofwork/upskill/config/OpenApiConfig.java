package com.futureofwork.upskill.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import java.util.List;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI upskillOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Plataforma de Upskilling 2030+")
                        .description("API RESTful para apoiar jornadas de upskilling/reskilling alinhadas ao Futuro do Trabalho,"
                                + " promovendo competencias ligadas aos ODS 4, 8, 9 e 10.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Time Global Solution 2025")
                                .email("contato@futureofwork.com"))
                        .license(new License()
                                .name("Uso educacional")))
                .servers(List.of(new Server()
                        .url("http://localhost:8080")
                        .description("Ambiente local")));
    }

    @Bean
    public GroupedOpenApi plataformaApiGroup() {
        return GroupedOpenApi.builder()
                .group("Plataforma")
                .pathsToMatch("/api/**")
                .build();
    }
}
