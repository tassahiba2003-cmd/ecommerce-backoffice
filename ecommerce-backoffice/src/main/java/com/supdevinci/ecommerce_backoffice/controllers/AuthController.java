package com.supdevinci.ecommerce_backoffice.controllers;

import com.supdevinci.ecommerce_backoffice.dtos.LoginRequest;
import com.supdevinci.ecommerce_backoffice.dtos.RegisterRequest;
import com.supdevinci.ecommerce_backoffice.models.User;
import com.supdevinci.ecommerce_backoffice.repositories.UserRepository;
import com.supdevinci.ecommerce_backoffice.security.JwtUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*") // Permet à n'importe quel frontend de communiquer avec cette API
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtils jwtUtils) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
    }

    // Endpoint d'inscription (POST /api/auth/register)
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        // 1. Vérifier si l'utilisateur existe déjà
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Erreur : Ce nom d'utilisateur est déjà pris !");
        }

        // 2. Créer le nouvel utilisateur
        User newUser = new User();
        newUser.setUsername(request.getUsername());
        newUser.setEmail(request.getEmail());
        
        // On crypte le mot de passe avant de le sauvegarder
        newUser.setPassword(passwordEncoder.encode(request.getPassword()));
        
        // Rôle en dur comme demandé dans le sujet
        newUser.setRoles("USER");

        // 3. Sauvegarder en base de données
        userRepository.save(newUser);

        return ResponseEntity.status(HttpStatus.CREATED).body("Utilisateur enregistré avec succès !");
    }

    // Endpoint de connexion (POST /api/auth/login)
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        // 1. Chercher l'utilisateur en base de données
        Optional<User> userOptional = userRepository.findByUsername(request.getUsername());

        if (userOptional.isPresent()) {
            User user = userOptional.get();

            // 2. Vérifier si le mot de passe correspond (celui en clair VS celui crypté en base)
            if (passwordEncoder.matches(request.getPassword(), user.getPassword())) {
                
                // 3. Générer le jeton JWT
                String token = jwtUtils.generateToken(user.getUsername(), user.getRoles());

                // 4. Renvoyer le jeton au client
                Map<String, String> response = new HashMap<>();
                response.put("token", token);
                response.put("role", user.getRoles());
                return ResponseEntity.ok(response);
            }
        }

        // Si l'utilisateur n'existe pas ou que le mot de passe est faux
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Erreur : Identifiants incorrects !");
    }
}