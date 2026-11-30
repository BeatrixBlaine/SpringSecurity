package com.springsecuritycourse.mysecurityapp.service.impl;

import com.springsecuritycourse.mysecurityapp.entity.Accounts;
import com.springsecuritycourse.mysecurityapp.exception.AccountsNotFoundException;
import com.springsecuritycourse.mysecurityapp.repository.AccountsRepository;
import com.springsecuritycourse.mysecurityapp.service.AccountsService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccountsServiceImpl implements AccountsService {

    private final AccountsRepository accountsRepository;

    public AccountsServiceImpl(AccountsRepository accountsRepository) {
        this.accountsRepository = accountsRepository;
    }

    @Override
    public Accounts findByCustomerId(long customerId) {

        Accounts accounts = accountsRepository.findByCustomerId(customerId);

        if(accounts == null) {
            throw new AccountsNotFoundException("Account not found");
        }

        return accountsRepository.findByCustomerId(customerId);
    }

    @Override
    public List<Accounts> findAll() {
        return List.of();
    }

    @Override
    public Optional<Accounts> findById(String accountNumber) {
        return Optional.empty();
    }

    @Override
    public Accounts save(Accounts accounts) {
        return null;
    }

    @Override
    public void deleteById(String accountNumber) {

    }
}
