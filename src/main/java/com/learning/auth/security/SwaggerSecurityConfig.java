package com.learning.auth.security;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerSecurityConfig {

  @Bean
  public OpenAPI customOpenAPI() {
    return new OpenAPI()
        // 1. Define the Security Scheme (Bearer Token)
        .components(
            new Components()
                .addSecuritySchemes(
                    "bearerAuth",
                    new SecurityScheme()
                        .type(SecurityScheme.Type.HTTP)
                        .scheme("bearer")
                        .bearerFormat("JWT"))) // Optional, just for documentation

        // 2. Apply it globally to all paths
        .addSecurityItem(new SecurityRequirement().addList("bearerAuth"));
  }
}
