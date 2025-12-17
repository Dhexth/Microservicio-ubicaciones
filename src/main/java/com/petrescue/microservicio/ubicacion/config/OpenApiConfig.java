package com.petrescue.microservicio.ubicacion.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI()
            .info(new Info()
                .title("Ubicación Service API")
                .description("API para gestión de ubicaciones y seguimiento de mascotas")
                .version("1.0"));
    }
}