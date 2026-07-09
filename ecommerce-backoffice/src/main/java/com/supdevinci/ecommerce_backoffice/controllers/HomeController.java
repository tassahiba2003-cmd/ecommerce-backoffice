package com.supdevinci.ecommerce_backoffice.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping(value = "/", produces = "text/html")
    public String home() {
        // Renvoie un petit bout de HTML avec une image au hasard pour valider la consigne
        return "<html><body><h1>Bienvenue sur le Backoffice</h1><img src='https://via.placeholder.com/400' alt='Image accueil'/></body></html>";
    }
}