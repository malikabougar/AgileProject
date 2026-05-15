package com.agile.project.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Agile Project Management API")
                        .version("1.0.0")
                        .description("API REST pour la gestion de projets Agile avec Product Backlog, Epics, User Stories et système de priorisation (MoSCoW, WSJF)")
                        .contact(new Contact()
                                .name("Votre Nom")
                                .email("votre.email@example.com")
                                .url("https://github.com/votre-repo"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}


