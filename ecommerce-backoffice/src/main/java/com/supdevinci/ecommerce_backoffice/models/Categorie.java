package com.supdevinci.ecommerce_backoffice.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data 
public class Categorie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
}