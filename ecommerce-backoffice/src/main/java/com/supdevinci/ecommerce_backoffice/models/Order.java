package com.supdevinci.ecommerce_backoffice.models;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Data
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    private LocalDateTime orderDate = LocalDateTime.now();
    private double totalAmount;
    
    private String status = "PENDING"; // PENDING, PROCESSING, SHIPPED, DELIVERED
    
    @ManyToOne
    private Product produit;
    
    private int quantite;
}