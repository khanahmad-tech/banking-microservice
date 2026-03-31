package com.loan.service;

import com.loan.dto.LoanDto;
import com.loan.entity.Loan;

public interface LoanService {
    void applyLoan(LoanDto dto);
    Loan getLoan(Long id);
    void closeLoan(Long id);
}
