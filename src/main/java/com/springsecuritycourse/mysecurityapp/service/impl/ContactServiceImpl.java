package com.springsecuritycourse.mysecurityapp.service.impl;

import com.springsecuritycourse.mysecurityapp.entity.Contact;
import com.springsecuritycourse.mysecurityapp.repository.ContactRepository;
import com.springsecuritycourse.mysecurityapp.service.ContactService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContactServiceImpl implements ContactService {

    private final ContactRepository contactRepository;

    public ContactServiceImpl(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @Override
    public List<Contact> findAll() {
        return List.of();
    }

    @Override
    public Optional<Contact> findById(String contactId) {
        return Optional.empty();
    }

    @Override
    public Contact save(Contact contact) {
        return contactRepository.save(contact);
    }

    @Override
    public void deleteById(String contactId) {

    }
}
