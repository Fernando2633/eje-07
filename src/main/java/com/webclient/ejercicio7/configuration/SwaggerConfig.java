package com.webclient.ejercicio7.configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "API RESTful de Vehículos y Entrenadores",
                version = "1.0.0",
                description = "API RESTful desarrollada en Spring Boot 3 con Arquitectura por Capas, soporte HATEOAS (Nivel 3 del Modelo de Madurez de Richardson), validación de parámetros y documentación con OpenAPI 3 / Swagger.",
                termsOfService = "https://github.com/Fernando2633/eje-07",
                contact = @Contact(
                        name = "Fernando - Desarrollo Web Cliente",
                        email = "fernando2633@users.noreply.github.com",
                        url = "https://github.com/Fernando2633/eje-07"
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "https://www.apache.org/licenses/LICENSE-2.0"
                )
        ),
        servers = {
                @Server(url = "http://localhost:8080", description = "Servidor Local de Desarrollo"),
                @Server(url = "https://eje-07.onrender.com", description = "Servidor en Producción (Render)")
        }
)
public class SwaggerConfig {
}
