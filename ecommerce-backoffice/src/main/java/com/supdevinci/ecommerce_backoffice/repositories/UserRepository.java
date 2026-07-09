package com.supdevinci.ecommerce_backoffice.repositories;

import com.supdevinci.ecommerce_backoffice.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}