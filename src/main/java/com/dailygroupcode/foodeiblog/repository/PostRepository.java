package com.dailygroupcode.foodeiblog.repository;

import com.dailygroupcode.foodeiblog.model.Posts;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Posts, String> {
    Page<Posts> findAll(Pageable pageable);
    Page<Posts> findAllByStatus(String status, Pageable pageable);
    Page<Posts> findByTitleContainingIgnoreCase (String title, Pageable Pageable);
    @Query
            ("SELECT p FROM Posts p " +
            "WHERE (:name IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%'))) " +
            "AND (:title IS NULL OR LOWER(p.title) LIKE LOWER(CONCAT('%', :title, '%'))) " +
            "AND (:create_at IS NULL OR CAST(p.createAt AS string) LIKE CONCAT('%', :create_at, '%')) " +
            "AND (:update_at IS NULL OR CAST(p.updateAt AS string) LIKE CONCAT('%', :update_at, '%'))")
    Page<Posts> search(String name, String title, String create_at, String update_at, Pageable pageable);

}
