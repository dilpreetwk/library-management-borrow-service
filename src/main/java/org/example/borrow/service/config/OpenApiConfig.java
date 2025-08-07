package org.example.borrow.service.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@OpenAPIDefinition(
        info = @Info(
                title = "Borrow Service API",
                version = "1.0",
                description = "API for managing users and their borrowings"
        )
)
@Configuration
public class OpenApiConfig {
}
