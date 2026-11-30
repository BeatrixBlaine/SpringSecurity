package com.springsecuritycourse.mysecurityapp.controller;

import com.springsecuritycourse.mysecurityapp.entity.Loans;
import com.springsecuritycourse.mysecurityapp.service.LoansService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class LoanController {

    private final LoansService loansService;

    public LoanController(LoansService loansService) {
        this.loansService = loansService;
    }

    @GetMapping("/myLoans")
    public List<Loans> getLoanDetails(@RequestParam long customerId) {
        return loansService.findByCustomerIdOrderByStartDtDesc(customerId);
    }

}
