package com.example.loan.controller;

import com.example.loan.dto.LoanDto;
import com.example.loan.dto.LoanRequest;
import com.example.loan.exception.BookOrMemberNotFoundException;
import com.example.loan.exception.LoanConflictException;
import com.example.loan.service.LoanService;
import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping("/loans")
    public ResponseEntity<?> createLoan(@RequestBody LoanRequest request) {

        if (request.memberId() == null || request.memberId() <= 0
                || request.bookId() == null || request.bookId() <= 0) {
            return ResponseEntity.status(400).body("Invalid data");
        }

        try {
            LoanDto loan = loanService.create(request.memberId(), request.bookId());
            return ResponseEntity.created(URI.create("/loans/" + loan.id())).body(loan);

        } catch (BookOrMemberNotFoundException e) {
            return ResponseEntity.status(404).body("Book or member not found");

        } catch (LoanConflictException e) {
            return ResponseEntity.status(409).body("Book is already lent");
        }
    }
}
