package com.example.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author Somesh kumar
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Demo1 API")
                        .description("Demo1 REST API Documentation")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Demo Team")
                                .email("demo@example.com")));
    }
}

