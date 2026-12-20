package com.springsecuritycourse.mysecurityapp.controller;

import com.springsecuritycourse.mysecurityapp.entity.Contact;
import com.springsecuritycourse.mysecurityapp.service.ContactService;
import org.springframework.security.access.prepost.PreFilter;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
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

    // filter the incoming request contactName != Test ? read the contactName : ignore the contactName
    @PostMapping("/contact")
    @PreFilter("filterObject.contactName != 'Test'")
    public Contact saveContactInquiryDetails(@RequestBody List<Contact> contact) {

        if (!contact.isEmpty()) {
            Contact tempContact = contact.getFirst();
            tempContact.setContactId(getServiceReqNumber());
            tempContact.setCreateDt(LocalDate.now());

            return contactService.save(tempContact);
        } else {
            return null;
        }
    }
}
