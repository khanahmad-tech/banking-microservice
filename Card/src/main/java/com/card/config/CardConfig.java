package com.card.config;

import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@ConfigurationProperties(prefix = "cards")
@Data
public class CardConfig {

    private String message;
    private ContactDetails contactDetails;
    private List<String> onCallSupport;

    @Data
    public static class ContactDetails {
        private String name;
        private String email;
    }
}