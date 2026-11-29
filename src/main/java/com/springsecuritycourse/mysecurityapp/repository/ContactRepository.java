package com.springsecuritycourse.mysecurityapp.repository;

import com.springsecuritycourse.mysecurityapp.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactRepository extends JpaRepository<Contact, String> {
}
