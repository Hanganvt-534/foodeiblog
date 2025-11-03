package com.dailygroupcode.foodeiblog.service.imp;

import com.dailygroupcode.foodeiblog.model.ContactMessage;
import com.dailygroupcode.foodeiblog.repository.ContactRepository;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@FieldDefaults(level = AccessLevel.PRIVATE)
@Transactional
@RequiredArgsConstructor
public class ContactService  {
    @Autowired
    ContactRepository contactRepository;
//    @Autowired
//    JavaMailSender mailSender
     public ContactMessage saveMessage(ContactMessage message){
         return contactRepository.save(message);
     }

//    public ContactMessage saveMessage(ContactMessage message){
//        ContactMessage saved = contactRepository.save(message);
//        sendNotification(saved);
//        return saved;
//    }
//    void sendNotification(ContactMessage message){
//        SimpleMailMessage mail;
//        mail.setTo("your-email@example.com");
//        mail.setSubject("New contact message from " + msg.getName());
//        mail.setText("Email: " + msg.getEmail() + "\nWebsite: " + msg.getWebsite() + "\nMessage:\n" + msg.getMessage());
//        mailSender.send(mail);
//    }


    }



