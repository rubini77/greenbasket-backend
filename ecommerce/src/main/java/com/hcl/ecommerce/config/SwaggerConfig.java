
package com.hcl.ecommerce.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration class for Swagger/OpenAPI documentation.
 * <p>
 * Defines the OpenAPI bean with API information, server details,
 * and JWT bearer authentication scheme for securing endpoints.
 */
@Configuration
public class SwaggerConfig {

    /**
     * Creates and configures the {@link OpenAPI} bean for the Auth Service API.
     * <p>
     * Sets up API metadata, server information, and security requirements
     * using JWT bearer authentication.
     *
     * @return a configured OpenAPI instance
     */
    @Bean
    OpenAPI customOpenAPI() {
        Server apiGatewayService = new Server()
                .url("http://localhost:8080")
                .description("API-Gateway");

        return new OpenAPI()
                .info(new Info().title("Auth Service API").version("1.0")
                        .description("API documentation for Auth Service"))
                .servers(List.of(apiGatewayService))
                .addSecurityItem(new SecurityRequirement().addList("BearerAuth"))
                .components(new io.swagger.v3.oas.models.Components().addSecuritySchemes("BearerAuth",
                        new SecurityScheme().name("BearerAuth").type(SecurityScheme.Type.HTTP).scheme("bearer")
                                .bearerFormat("JWT")));
    }
}
