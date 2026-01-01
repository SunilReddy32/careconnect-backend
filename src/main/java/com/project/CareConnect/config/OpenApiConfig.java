package com.project.CareConnect.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI careConnectOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("CareConnect API")
                        .description("Healthcare Appointment & Management System")
                        .version("1.0.0"));
    }
}

