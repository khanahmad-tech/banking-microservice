package com.card.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI cardAPI() {

        return new OpenAPI()
            .info(new Info()
                .title("Future Bank - Card Service API")
                .description(
                    "This microservice handles all Card related operations for Future Bank.\n\n" +
                    "Features:\n" +
                    "- Issue new debit/credit cards\n" +
                    "- Block or activate cards\n" +
                    "- Update credit limit\n" +
                    "- View cards by customer\n\n" +
                    "Part of Enterprise Banking Management System."
                )
                .version("v1.0.0")
                .contact(new Contact()
                    .name("Ahmad Husain")
                    .email("khanahmadhusain30@gmail.com")
                    .url("https://github.com/khanahmad-tech")
                )
            );
    }
}
