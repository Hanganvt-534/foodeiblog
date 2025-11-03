package com.dailygroupcode.foodeiblog.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "categories")
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ContactMessage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String name;
    String email;
    @Column(length = 1000)
    String message;
}































































































/*
Rất hay — phần bạn gửi là **Contact Form** (form liên hệ).
Mình sẽ giúp bạn viết **phần backend** (Spring Boot) đầy đủ cho tính năng này, bao gồm:
✅ Model (ContactMessage)
✅ Repository (ContactRepository)
✅ Service (ContactService)
✅ Controller (ContactController)
✅ Xử lý gửi email (tùy chọn, nếu bạn muốn có thông báo khi có người gửi form)

---

### 🧩 1. Entity: `ContactMessage.java`

```java
package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "contact_messages")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContactMessage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String website;

    @Column(length = 1000)
    private String message;
}
```

---

### 📦 2. Repository: `ContactRepository.java`

```java
package com.example.demo.repository;

import com.example.demo.model.ContactMessage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<ContactMessage, Long> {
}
```

---

### ⚙️ 3. Service: `ContactService.java`

```java
package com.example.demo.service;

import com.example.demo.model.ContactMessage;
import com.example.demo.repository.ContactRepository;
import org.springframework.stereotype.Service;

@Service
public class ContactService {
    private final ContactRepository contactRepository;

    public ContactService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    public ContactMessage saveMessage(ContactMessage message) {
        return contactRepository.save(message);
    }
}
```

---

### 🌐 4. Controller: `ContactController.java`

```java
package com.example.demo.controller;

import com.example.demo.model.ContactMessage;
import com.example.demo.service.ContactService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "*")
public class ContactController {
    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @PostMapping("/submit")
    public ResponseEntity<?> submitMessage(@RequestBody ContactMessage message) {
        ContactMessage saved = contactService.saveMessage(message);
        return ResponseEntity.ok(saved);
    }
}
```

---

### 💾 5. (Tuỳ chọn) Gửi email tự động khi người dùng gửi form

Nếu bạn muốn nhận email khi có người gửi liên hệ, thêm vào `ContactService.java` đoạn sau:

```java
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class ContactService {
    @Autowired
    private ContactRepository contactRepository;

    @Autowired
    private JavaMailSender mailSender;

    public ContactMessage saveMessage(ContactMessage message) {
        ContactMessage saved = contactRepository.save(message);
        sendNotification(saved);
        return saved;
    }

    private void sendNotification(ContactMessage msg) {
        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo("your-email@example.com");
        mail.setSubject("New contact message from " + msg.getName());
        mail.setText("Email: " + msg.getEmail() + "\nWebsite: " + msg.getWebsite() + "\nMessage:\n" + msg.getMessage());
        mailSender.send(mail);
    }
}
```

> ⚙️ Cấu hình SMTP trong `application.properties`:

```properties
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your_email@gmail.com
spring.mail.password=your_app_password
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

---

### 💡 6. Frontend gửi request

Form của bạn (HTML/React/Vue) sẽ gửi dữ liệu về:

```
POST http://localhost:8080/api/contact/submit
Body (JSON):
{
  "name": "Nguyen Trai",
  "email": "abc@gmail.com",
  "website": "https://greenorganic.com",
  "message": "Hello, I want to ask about your products."
}
```

---

Bạn có muốn mình **thêm luôn phần cấu trúc thư mục đầy đủ** cho project backend (theo chuẩn Spring Boot gồm `controller`, `service`, `repository`, `model`, `config`) để bạn dễ triển khai không?

 */
