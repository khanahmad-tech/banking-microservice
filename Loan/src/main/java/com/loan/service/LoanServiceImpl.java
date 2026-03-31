package com.loan.service;

import org.springframework.stereotype.Service;
import com.loan.dto.LoanDto;
import com.loan.entity.Loan;
import com.loan.enums.LoanStatus;
import com.loan.exception.ResourceNotFoundException;
import com.loan.mapper.LoanMapper;
import com.loan.repository.LoanRepository;

@Service
public class LoanServiceImpl implements LoanService {

    private final LoanRepository repo;

    public LoanServiceImpl(LoanRepository repo) {
        this.repo = repo;
    }

    @Override
    public void applyLoan(LoanDto dto) {

        Loan l = LoanMapper.toEntity(dto);

        double interest = 8.5;
        double total = dto.getLoanAmount() +
                       (dto.getLoanAmount() * interest / 100);

        l.setInterestRate(interest);
        l.setTotalPayable(total);
        l.setOutstandingAmount(total);
        l.setEmiAmount(total / dto.getTenureMonths());
        l.setStatus(LoanStatus.APPROVED);

        l.setBranch("Future Bank");
        l.setApprovedBy("Loan Manager");

        repo.save(l);
    }

    @Override
    public Loan getLoan(Long id) {
        return repo.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("Loan not found: " + id));
    }

    @Override
    public void closeLoan(Long id) {
        Loan l = getLoan(id);
        l.setStatus(LoanStatus.CLOSED);
        repo.save(l);
    }
}
