package com.example.loan.service;

import com.example.loan.dto.LoanDto;

import org.springframework.stereotype.Service;
@Service
public class StubLoanService implements LoanService {
    @Override
    public LoanDto create(long memberId, long bookId) {
        return new LoanDto(1, memberId, bookId);
    }
}
