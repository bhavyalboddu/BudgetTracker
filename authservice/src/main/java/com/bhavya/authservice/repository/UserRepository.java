package com.bhavya.authservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bhavya.authservice.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
    void deleteByEmail(String email);
}
