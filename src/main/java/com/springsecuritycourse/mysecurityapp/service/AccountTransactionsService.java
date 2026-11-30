package com.springsecuritycourse.mysecurityapp.service;

import com.springsecuritycourse.mysecurityapp.entity.AccountTransactions;
import com.springsecuritycourse.mysecurityapp.entity.Accounts;

import java.util.List;
import java.util.Optional;

public interface AccountTransactionsService {

    List<AccountTransactions> findByCustomerIdOrderByTransactionDtDesc(long customerId);

    List<AccountTransactions> findAll();
    Optional<AccountTransactions> findById(String transactionId);
    AccountTransactions save(AccountTransactions accountTransactions);
    void deleteById(String transactionId);


}
