package com.springsecuritycourse.mysecurityapp.repository;

import com.springsecuritycourse.mysecurityapp.entity.Loans;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoansRepository extends JpaRepository<Loans, Long> {

    @PreAuthorize("hasAuthority('VIEWLOANS')")
    List<Loans> findByCustomerIdOrderByStartDtDesc(long customerId);

}
