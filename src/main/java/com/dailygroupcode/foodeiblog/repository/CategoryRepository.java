package com.dailygroupcode.foodeiblog.repository;

import com.dailygroupcode.foodeiblog.model.Categories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Categories, Long> {
List<Categories> findAll();
Optional<Categories> findById(long id);
Categories findByNameIgnoreCase(String name);
}
