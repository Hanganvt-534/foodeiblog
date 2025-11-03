package com.dailygroupcode.foodeiblog.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column(name = "name", nullable = false)
    String name;
    @NotBlank
    String email;
    String password;
    String avatar;
    @Enumerated(EnumType.STRING)
    Role role;// admin', 'author', 'subscriber' , mac dinh la " author"
    public enum Role{
        ADMIN, AUTHOR, SUBSCRIBER;
    }
    @CreationTimestamp // tu dong gan thoi gian thuc tai
    @Column(name = "create_at", updatable = false)
    LocalDateTime create_at;
    @UpdateTimestamp
    @Column(name = "update_at")
    LocalDateTime update_at;
    Boolean enabled = true; // trang thai bat
    String resetToken;

}
