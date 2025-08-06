package com.example.mortgagebackend.repository;

import com.example.mortgagebackend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional; // Added import

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email); // Updated return type
}