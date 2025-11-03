package com.dailygroupcode.foodeiblog.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
@Table(name = "about")
public class About {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String title;
    String content;
    @Column(columnDefinition = "TEXT") // Ép kiểu cột trong database phải là TEXT thay vì kiểu mặc định (như VARCHAR(255)).
    String description;
    String image;

}
