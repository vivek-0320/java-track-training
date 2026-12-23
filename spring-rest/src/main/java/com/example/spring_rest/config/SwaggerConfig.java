package com.example.spring_rest.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI userDoc() {
        return new OpenAPI().info(new Info()
                .title("User Management API")
                .description("Spring REST Login and Registration")
                .version("1.0.0"));
    }
}
