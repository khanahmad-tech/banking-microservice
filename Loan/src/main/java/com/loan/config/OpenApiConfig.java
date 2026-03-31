package com.loan.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI loanAPI() {

        return new OpenAPI()
            .info(new Info()
                .title("Future Bank - Loan Service API")
                .description(
                    "This microservice manages all Loan related operations for Future Bank.\n\n" +
                    "Features:\n" +
                    "- Apply new loans\n" +
                    "- View loan details\n" +
                    "- Close loans\n" +
                    "- EMI and interest calculation\n\n" +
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
