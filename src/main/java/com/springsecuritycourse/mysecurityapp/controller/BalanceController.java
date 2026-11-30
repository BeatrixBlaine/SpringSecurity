package com.springsecuritycourse.mysecurityapp.controller;

import com.springsecuritycourse.mysecurityapp.entity.AccountTransactions;
import com.springsecuritycourse.mysecurityapp.service.AccountTransactionsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BalanceController {

    private final AccountTransactionsService accountTransactionsService;

    public BalanceController(AccountTransactionsService accountTransactionsService) {
        this.accountTransactionsService = accountTransactionsService;
    }

    @GetMapping("/myBalance")
    public List<AccountTransactions> getBalance(@RequestParam long customerId) {
        return accountTransactionsService.findByCustomerIdOrderByTransactionDtDesc(customerId);
    }

}
