package com.springsecuritycourse.mysecurityapp.service;

import com.springsecuritycourse.mysecurityapp.entity.Accounts;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AccountsService {

    Accounts findByCustomerId(long customerId);

    List<Accounts> findAll();
    Optional<Accounts> findById(String accountNumber);
    Accounts save(Accounts accounts);
    void deleteById(String accountNumber);

}
