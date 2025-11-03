package com.dailygroupcode.foodeiblog.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.util.Set;

@Entity
@Table(name = "tags")
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Tags {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    String id;
    String name;
    @ManyToMany(mappedBy = "tags")
    Set<Posts> post;
    String roleTag;
}
