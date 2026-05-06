package com.casestudy.common.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        final String securitySchemeName = "bearerAuth";

        return new OpenAPI()
                .info(new Info()
                        .title("Electronic Voting System APIs")
                        .version("1.0")
                        .description("Microservices APIs for the electronic voting system case study.")
                        .contact(new Contact()
                                .name("Case Study Team")
                                .email("team@casestudy.local")))

                // Add security globally
                .addSecurityItem(new SecurityRequirement()
                        .addList(securitySchemeName))

                // Define JWT Bearer scheme
                .schemaRequirement(
                        securitySchemeName,
                        new SecurityScheme()
                                .name(securitySchemeName)
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                );
    }
}