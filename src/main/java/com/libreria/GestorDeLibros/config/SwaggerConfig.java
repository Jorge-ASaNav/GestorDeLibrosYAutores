package com.libreria.GestorDeLibros.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static java.awt.SystemColor.info;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI(){
        return new OpenAPI()
                .info(new Info()
                        .title("API Gestor de Libros y Autores")
                        .version("1.0")
                        .description("API Rest creada para gestionar el uso de autores y libros, creada en SpringBoot y Java"));
    }
}
