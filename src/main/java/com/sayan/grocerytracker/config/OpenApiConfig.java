package com.sayan.grocerytracker.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI groceryTrackerOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Grocery Tracker API")
                        .description("Backend APIs for Family Grocery Tracker application")
                        .version("v1.0"));
    }
}
