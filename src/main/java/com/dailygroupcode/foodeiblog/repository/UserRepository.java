package com.dailygroupcode.foodeiblog.repository;

import com.dailygroupcode.foodeiblog.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<Users, Long> {
    Optional<Users> findByEmail(String email);
    Users findByName(String Name);
    Optional<Users> findByResetToken(String Token);
    boolean existsByEmail(String email);
}
