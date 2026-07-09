package com.supdevinci.ecommerce_backoffice.controllers;

import com.supdevinci.ecommerce_backoffice.models.Product;
import com.supdevinci.ecommerce_backoffice.repositories.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin("*")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // GET /api/products - Liste de tous les produits
    @GetMapping
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // GET /api/products/{id} - Détail d'un produit spécifique
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        // Retourne le produit s'il existe, sinon retourne null
        return productRepository.findById(id).orElse(null);
    }

    // GET /api/products/search?name=texte
    @GetMapping("/search")
    public List<Product> searchProducts(@RequestParam String name) {
        // Utilise la méthode qu'on a créée dans le repository
        return productRepository.findByNameContainingIgnoreCase(name);
    }
}