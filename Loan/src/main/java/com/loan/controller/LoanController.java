package com.loan.controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import com.loan.config.LoanConfig;
import com.loan.dto.LoanDto;
import com.loan.entity.Loan;
import com.loan.service.LoanService;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService service;
    private final LoanConfig config;

    public LoanController(LoanService service, LoanConfig config) {
        this.service = service;
        this.config = config;
    }

    @PostMapping("/apply")
    public String apply(@Valid @RequestBody LoanDto dto) {
        service.applyLoan(dto);
        return "Loan approved successfully";
    }

    @GetMapping("/{id}")
    public Loan get(@PathVariable Long id) {
        return service.getLoan(id);
    }

    @PutMapping("/{id}/close")
    public String close(@PathVariable Long id) {
        service.closeLoan(id);
        return "Loan closed";
    }

    //CONFIG API
    @GetMapping("/config")
    public LoanConfig getConfig() {
        return config;
    }
}