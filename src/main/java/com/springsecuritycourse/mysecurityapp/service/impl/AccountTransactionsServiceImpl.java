package com.springsecuritycourse.mysecurityapp.service.impl;

import com.springsecuritycourse.mysecurityapp.entity.AccountTransactions;
import com.springsecuritycourse.mysecurityapp.exception.AccountTransactionsNotFoundException;
import com.springsecuritycourse.mysecurityapp.repository.AccountTransactionsRepository;
import com.springsecuritycourse.mysecurityapp.service.AccountTransactionsService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccountTransactionsServiceImpl implements AccountTransactionsService {

    private final AccountTransactionsRepository accountTransactionsRepository;

    public AccountTransactionsServiceImpl(AccountTransactionsRepository accountTransactionsRepository) {
        this.accountTransactionsRepository = accountTransactionsRepository;
    }

    @Override
    public List<AccountTransactions> findByCustomerIdOrderByTransactionDtDesc(long customerId) {

        List<AccountTransactions> accountTransactionsList = accountTransactionsRepository.findByCustomerIdOrderByTransactionDtDesc(customerId);

        if(accountTransactionsList.isEmpty()) {
            throw new AccountTransactionsNotFoundException("There's no available transactions");
        }

        return accountTransactionsList;
    }

    @Override
    public List<AccountTransactions> findAll() {
        return List.of();
    }

    @Override
    public Optional<AccountTransactions> findById(String transactionId) {
        return Optional.empty();
    }

    @Override
    public AccountTransactions save(AccountTransactions accountTransactions) {
        return null;
    }

    @Override
    public void deleteById(String transactionId) {

    }
}
