package com.springsecuritycourse.mysecurityapp.service;

import com.springsecuritycourse.mysecurityapp.entity.Contact;

import java.util.List;
import java.util.Optional;

public interface ContactService {

    List<Contact> findAll();
    Optional<Contact> findById(String contactId);
    Contact save(Contact contact);
    void deleteById(String contactId);

}
