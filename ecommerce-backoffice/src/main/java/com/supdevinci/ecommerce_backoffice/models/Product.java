package com.supdevinci.ecommerce_backoffice.models;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private double price;
    
    @ManyToOne
    private Categorie category;
    
    private int stockQuantity;
    private LocalDateTime createdAt = LocalDateTime.now();
    private String lienImage;
}