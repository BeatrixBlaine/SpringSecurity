package com.springsecuritycourse.mysecurityapp.controller;

import com.springsecuritycourse.mysecurityapp.entity.Contact;
import com.springsecuritycourse.mysecurityapp.service.ContactService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.Random;

@RestController
@RequestMapping("/api")
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    public String getServiceReqNumber() {
        Random random = new Random();
        int ranNum = random.nextInt(999999999 - 9999) + 9999;
        return "SR" + ranNum;
    }

    @PostMapping("/contact")
    public Contact saveContactInquiryDetails(@RequestBody Contact contact) {

        contact.setContactId(getServiceReqNumber());
        contact.setCreateDt(LocalDate.now());

        return contactService.save(contact);
    }
}
