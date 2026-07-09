package com.supdevinci.ecommerce_backoffice.repositories;

import com.supdevinci.ecommerce_backoffice.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // Cette ligne permet de chercher un produit par son nom en ignorant les majuscules/minuscules
    List<Product> findByNameContainingIgnoreCase(String name);
}