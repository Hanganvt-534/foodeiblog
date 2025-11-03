package com.dailygroupcode.foodeiblog.repository;

import com.dailygroupcode.foodeiblog.model.Tags;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TagRepository extends JpaRepository<Tags, Long> {
    Optional<Tags> findByName(String name);
}
