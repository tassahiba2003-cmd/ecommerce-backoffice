package com.supdevinci.ecommerce_backoffice.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtils {

    // Une clé secrète générée automatiquement pour signer nos jetons JWT
    private final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    // Le jeton expirera après 24 heures (en millisecondes)
    private final int jwtExpirationMs = 86400000;

    // Méthode pour générer le jeton à partir du username et du rôle
    public String generateToken(String username, String role) {
        return Jwts.builder()
                .setSubject(username)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date((new Date()).getTime() + jwtExpirationMs))
                .signWith(key)
                .compact();
    }

    // Méthode pour extraire le username caché dans le jeton
    public String getUsernameFromToken(String token) {
        return Jwts.parserBuilder().setSigningKey(key).build()
                .parseClaimsJws(token).getBody().getSubject();
    }

    // Méthode pour extraire le rôle caché dans le jeton
    public String getRoleFromToken(String token) {
        return Jwts.parserBuilder().setSigningKey(key).build()
                .parseClaimsJws(token).getBody().get("role", String.class);
    }

    // Méthode pour vérifier si le jeton est toujours valide et non expiré
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}