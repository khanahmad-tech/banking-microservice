package com.loan.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import com.loan.enums.*;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Loan extends BaseEntity {

    @Id
    @GeneratedValue
    private Long loanId;

    @Enumerated(EnumType.STRING)
    private LoanType loanType;

    private double loanAmount;
    private double interestRate;
    private int tenureMonths;

    private double emiAmount;
    private double totalPayable;
    private double outstandingAmount;

    @Enumerated(EnumType.STRING)
    private LoanStatus status;

    private Long customerId;
    private String branch;
    private String approvedBy;

    // getters setters
}
