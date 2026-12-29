package com.cvr.studentapp.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenAPIConfig {
    @Bean
    public OpenAPI studentAppOpenAPI() {
        return new OpenAPI()
                .info(new Info().title("Student Demo App API")
                .description("API documentation for Student Demo Application using OpenAPI")
                .version("1.0.0"));
    }
    
}
