package com.supdevinci.ecommerce_backoffice.controllers;

import com.supdevinci.ecommerce_backoffice.models.Product;
import com.supdevinci.ecommerce_backoffice.models.User;
import com.supdevinci.ecommerce_backoffice.repositories.ProductRepository;
import com.supdevinci.ecommerce_backoffice.repositories.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin("*")
public class AdminController {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public AdminController(ProductRepository productRepository, UserRepository userRepository) {
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    // ==========================================
    // GESTION DES PRODUITS (CRUD COMPLET)
    // ==========================================

    // POST /api/admin/products - Créer un produit
    @PostMapping("/products")
    public Product createProduct(@RequestBody Product product) {
        return productRepository.save(product);
    }

    // PUT /api/admin/products/{id} - Modifier un produit
    @PutMapping("/products/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product productDetails) {
        Optional<Product> optionalProduct = productRepository.findById(id);
        
        if (optionalProduct.isPresent()) {
            Product p = optionalProduct.get();
            p.setName(productDetails.getName());
            p.setDescription(productDetails.getDescription());
            p.setPrice(productDetails.getPrice());
            p.setStockQuantity(productDetails.getStockQuantity());
            p.setLienImage(productDetails.getLienImage());
            
            return ResponseEntity.ok(productRepository.save(p));
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE /api/admin/products/{id} - Supprimer un produit
    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productRepository.deleteById(id);
    }


    // ==========================================
    // GESTION DES UTILISATEURS
    // ==========================================

    // GET /api/admin/users - Voir tous les utilisateurs
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // PUT /api/admin/users/{id}/role?newRole=ADMIN - Changer le rôle d'un utilisateur
    @PutMapping("/users/{id}/role")
    public ResponseEntity<User> updateUserRole(@PathVariable Long id, @RequestParam String newRole) {
        Optional<User> optionalUser = userRepository.findById(id);
        
        if (optionalUser.isPresent()) {
            User u = optionalUser.get();
            u.setRoles(newRole); // On peut passer "USER" ou "ADMIN"
            return ResponseEntity.ok(userRepository.save(u));
        }
        return ResponseEntity.notFound().build();
    }
}