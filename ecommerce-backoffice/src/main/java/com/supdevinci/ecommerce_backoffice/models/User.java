package com.supdevinci.ecommerce_backoffice.models;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String email;
    private String password;
    private String roles; // On stockera "USER" ou "ADMIN"
    private boolean enabled = true;
    private LocalDateTime createdAt = LocalDateTime.now();
}