package com.springsecuritycourse.mysecurityapp.service;

import com.springsecuritycourse.mysecurityapp.entity.Loans;

import java.util.List;
import java.util.Optional;

public interface LoansService {

    List<Loans> findByCustomerIdOrderByStartDtDesc(long customerId);

    List<Loans> findAll();
    Optional<Loans> findById(long loanNumber);
    Loans save(Loans loans);
    void deleteById(long loanNumber);

}
