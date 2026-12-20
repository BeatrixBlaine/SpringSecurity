package com.springsecuritycourse.mysecurityapp.controller;

import com.springsecuritycourse.mysecurityapp.entity.AccountTransactions;
import com.springsecuritycourse.mysecurityapp.service.AccountTransactionsService;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BalanceController {

    private final AccountTransactionsService accountTransactionsService;

    public BalanceController(AccountTransactionsService accountTransactionsService) {
        this.accountTransactionsService = accountTransactionsService;
    }

    @GetMapping("/myBalance")
    // @PostAuthorize("hasAuthority('VIEWBALANCE')")
    public List<AccountTransactions> getBalance(@RequestParam long customerId) {
        return accountTransactionsService.findByCustomerIdOrderByTransactionDtDesc(customerId);
    }

}
