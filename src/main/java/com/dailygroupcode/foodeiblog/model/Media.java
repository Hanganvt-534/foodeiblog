package com.dailygroupcode.foodeiblog.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.springframework.http.MediaType;

import java.awt.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "media")
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Media {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
@ManyToOne
    @JoinColumn(name = "post_id", nullable = false)
    Posts posts;
String file_url;
String fileName;
String file;
@Enumerated(EnumType.STRING)
    @Column(name = "media_type", nullable = false)
    MediaType mediaType;
public enum mediaType{
    FACEBOOK, GOOGLE,EMAIL, YOUTUBE;
}
LocalDateTime uploaded_at;


 }
