package com.dailygroupcode.foodeiblog.controller;

import com.dailygroupcode.foodeiblog.model.ContactMessage;
import com.dailygroupcode.foodeiblog.repository.ContactRepository;
import com.dailygroupcode.foodeiblog.service.imp.ContactService;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/contact")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ContactController {
    ContactService contactService;
    ContactRepository contactRepository;

    @PostMapping("/submit")
    public ResponseEntity<ContactMessage> submitMessage(@RequestBody ContactMessage  contactMessage){
        ContactMessage saved = contactService.saveMessage(contactMessage);
        return ResponseEntity.ok(contactMessage);
    }

}
