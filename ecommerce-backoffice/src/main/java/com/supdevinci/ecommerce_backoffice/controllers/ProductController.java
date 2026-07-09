package com.supdevinci.ecommerce_backoffice.controllers;

import com.supdevinci.ecommerce_backoffice.models.Product;
import com.supdevinci.ecommerce_backoffice.repositories.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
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

    // MODIFIÉ : GET /api/products - Liste de tous les produits (avec pagination)
    @GetMapping
    public Page<Product> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        // On demande à Spring de nous renvoyer une "Page" de résultats
        // Par défaut, c'est la page 0 avec 10 produits
        return productRepository.findAll(PageRequest.of(page, size));
    }

    // GET /api/products/{id} - Détail d'un produit spécifique (Pas de changement ici)
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        // Retourne le produit s'il existe, sinon retourne null
        return productRepository.findById(id).orElse(null);
    }

    // MODIFIÉ : GET /api/products/search?text=motcle
    @GetMapping("/search")
    public List<Product> searchProducts(@RequestParam String text) {
        // On donne le même texte pour chercher à la fois dans le nom et dans la catégorie
        return productRepository.findByNameContainingIgnoreCaseOrCategoryNameContainingIgnoreCase(text, text);
    }
}