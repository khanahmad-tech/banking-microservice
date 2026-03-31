package com.loan.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoanDto {

    @NotBlank
    private String loanType;

    @Positive
    private double loanAmount;

    @Positive
    private int tenureMonths;

    @NotNull
    private Long customerId;

    // getters setters
}
