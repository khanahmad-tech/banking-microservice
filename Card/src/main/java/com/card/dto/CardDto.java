package com.card.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@AllArgsConstructor
@NoArgsConstructor
public class CardDto {

    @NotBlank
    private String cardType;

    @NotBlank
    private String cardCategory;

    @Positive
    private double creditLimit;

    @NotBlank
    private String cardHolderName;

    @NotNull
    private Long customerId;

    // getters & setters
}
