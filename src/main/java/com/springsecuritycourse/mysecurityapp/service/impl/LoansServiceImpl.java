package com.springsecuritycourse.mysecurityapp.service.impl;

import com.springsecuritycourse.mysecurityapp.entity.Loans;
import com.springsecuritycourse.mysecurityapp.exception.LoansNotFoundException;
import com.springsecuritycourse.mysecurityapp.repository.LoansRepository;
import com.springsecuritycourse.mysecurityapp.service.LoansService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LoansServiceImpl implements LoansService {

    private final LoansRepository loansRepository;

    public LoansServiceImpl(LoansRepository loansRepository) {
        this.loansRepository = loansRepository;
    }

    @Override
    public List<Loans> findByCustomerIdOrderByStartDtDesc(long customerId) {

        List<Loans> loansList = loansRepository.findByCustomerIdOrderByStartDtDesc(customerId);

        if(loansList.isEmpty()) {
            throw new LoansNotFoundException("There are no loan records available");
        }

        return loansList;
    }

    @Override
    public List<Loans> findAll() {
        return List.of();
    }

    @Override
    public Optional<Loans> findById(long loanNumber) {
        return Optional.empty();
    }

    @Override
    public Loans save(Loans loans) {
        return null;
    }

    @Override
    public void deleteById(long loanNumber) {

    }
}
