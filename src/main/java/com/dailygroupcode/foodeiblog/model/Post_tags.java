package com.dailygroupcode.foodeiblog.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "Post_tags")
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Post_tags {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @ManyToOne
    @JoinColumn(name ="tag_id", nullable = false)
    Tags tags;

}
