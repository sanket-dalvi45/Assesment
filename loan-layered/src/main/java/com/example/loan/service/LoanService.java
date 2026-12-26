package com.example.loan.service;

import com.example.loan.dto.LoanDto;

public interface LoanService {
    LoanDto create(long memberId, long bookId);
}
