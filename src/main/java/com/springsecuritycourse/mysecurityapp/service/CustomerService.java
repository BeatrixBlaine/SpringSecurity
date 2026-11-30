package com.springsecuritycourse.mysecurityapp.service;

import com.springsecuritycourse.mysecurityapp.entity.Customer;

import java.util.Optional;

public interface CustomerService {

    Optional<Customer> findByEmail(String email);
    Customer save(Customer customer);

}
