package com.db.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.db.entities.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
