package com.supdevinci.ecommerce_backoffice.controllers;

import com.supdevinci.ecommerce_backoffice.dtos.OrderRequest;
import com.supdevinci.ecommerce_backoffice.models.Order;
import com.supdevinci.ecommerce_backoffice.models.Product;
import com.supdevinci.ecommerce_backoffice.models.User;
import com.supdevinci.ecommerce_backoffice.repositories.OrderRepository;
import com.supdevinci.ecommerce_backoffice.repositories.ProductRepository;
import com.supdevinci.ecommerce_backoffice.repositories.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin("*")
public class OrderController {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public OrderController(OrderRepository orderRepository, ProductRepository productRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    // Fonction utilitaire pour récupérer l'utilisateur actuellement connecté
    private User getAuthenticatedUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username).orElse(null);
    }

    // POST /api/orders - Créer une commande
    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody OrderRequest request) {
        User currentUser = getAuthenticatedUser();
        if (currentUser == null) {
            return ResponseEntity.status(401).body("Utilisateur non authentifié.");
        }

        Optional<Product> optionalProduct = productRepository.findById(request.getProductId());
        if (optionalProduct.isEmpty()) {
            return ResponseEntity.badRequest().body("Produit introuvable.");
        }

        Product product = optionalProduct.get();

        // Vérification très simple du stock
        if (product.getStockQuantity() < request.getQuantite()) {
            return ResponseEntity.badRequest().body("Stock insuffisant.");
        }

        // Création de la commande
        Order newOrder = new Order();
        newOrder.setUser(currentUser);
        newOrder.setProduit(product);
        newOrder.setQuantite(request.getQuantite());
        newOrder.setTotalAmount(product.getPrice() * request.getQuantite());
        newOrder.setStatus("PENDING");

        // Mise à jour du stock du produit
        product.setStockQuantity(product.getStockQuantity() - request.getQuantite());
        productRepository.save(product);

        // Sauvegarde de la commande
        orderRepository.save(newOrder);

        return ResponseEntity.ok("Commande créée avec succès !");
    }

    // GET /api/orders/my-orders - Voir ses propres commandes
    @GetMapping("/my-orders")
    public ResponseEntity<?> getMyOrders() {
        User currentUser = getAuthenticatedUser();
        if (currentUser == null) {
            return ResponseEntity.status(401).body("Utilisateur non authentifié.");
        }

        List<Order> myOrders = orderRepository.findByUser(currentUser);
        return ResponseEntity.ok(myOrders);
    }
}