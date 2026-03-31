package com.loan.mapper;

import com.loan.dto.LoanDto;
import com.loan.entity.Loan;
import com.loan.enums.LoanType;

public class LoanMapper {

    public static Loan toEntity(LoanDto dto) {
        Loan l = new Loan();
        l.setLoanType(LoanType.valueOf(dto.getLoanType()));
        l.setLoanAmount(dto.getLoanAmount());
        l.setTenureMonths(dto.getTenureMonths());
        l.setCustomerId(dto.getCustomerId());
        return l;
    }
}
