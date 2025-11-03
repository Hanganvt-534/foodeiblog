package com.dailygroupcode.foodeiblog.repository;

import com.dailygroupcode.foodeiblog.model.Pages;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PagesRepository extends JpaRepository<Pages, String> {
    Optional<Pages> findBySlug(String slug);

//    List<PageRequest> findAll();
}
