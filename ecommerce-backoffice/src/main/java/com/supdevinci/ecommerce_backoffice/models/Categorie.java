package com.supdevinci.ecommerce_backoffice.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data // C'est la magie de Lombok : ça crée les getters et setters automatiquement en arrière-plan !
public class Categorie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
}