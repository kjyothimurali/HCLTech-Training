package com.cvr.moviesongapp.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI movieSongOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Movie and Song Management API")
                        .version("1.0")
                        .description("REST API to manage movies and their songs backed by MySQL."));
    }
}