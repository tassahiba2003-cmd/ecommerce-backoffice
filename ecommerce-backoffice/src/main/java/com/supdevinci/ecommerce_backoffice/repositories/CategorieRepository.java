package com.supdevinci.ecommerce_backoffice.repositories;

import com.supdevinci.ecommerce_backoffice.models.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategorieRepository extends JpaRepository<Categorie, Long> {
}