package sn.intrantSn.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import sn.intrantSn.entity.Utilisateur;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtil {
    @Value("${jwt.secret}")
    private  String secret;
    @Value("${jwt.expiration}")
    private Long expiration;
    public String generateToken(Utilisateur utilisateur){
        Map<String, Object>claims = new HashMap<>();
        claims.put("role",utilisateur.getRole());
        return Jwts.builder()
                .claims(claims)
                .subject(utilisateur.getEmail())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(Keys.hmacShaKeyFor(secret.getBytes()))
                .compact();
    }
    public Claims extractClaims(String token) {
        return Jwts.parser()
                .verifyWith(Keys.hmacShaKeyFor(secret.getBytes()))
                .build().parseSignedClaims(token).getPayload();
    }
    public String extractEmail(String token){
        return extractClaims(token).getSubject();
    }
    public boolean isTokenValid(String token){
       return !extractClaims(token).getExpiration().before(new Date());
    }
}
