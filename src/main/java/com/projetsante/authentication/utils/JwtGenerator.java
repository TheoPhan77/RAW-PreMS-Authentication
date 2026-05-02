package com.projetsante.authentication.utils;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.core.Authentication;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
public class JwtGenerator {
    public static final long JWT_EXPIRATION = 7000000;
    public static final String JWT_SECRET = "projetsante2024SecretKeyPourJWTprojetsante2024SecretKeyPourJWT";
    public static String generateToken(Authentication authentication, String compteId, String role, String professionnelId) {
        String identifiant = authentication.getName();
        Date currentDate = new Date();
        Date expireDate = new Date(currentDate.getTime() + JWT_EXPIRATION);
        Map<String, Object> claims = new HashMap<>();
        claims.put("compteId", compteId);
        claims.put("role", role);
        claims.put("professionnelId", professionnelId);
        return Jwts.builder()
                .setSubject(identifiant)
                .setIssuedAt(currentDate)
                .setExpiration(expireDate)
                .signWith(getKey())
                .addClaims(claims)
                .compact();
    }
    public static String getIdentifiantFromJwt(String token) { return getClaims(token).getSubject(); }
    public static String getRoleFromJwt(String token) { return (String) getClaims(token).get("role"); }
    public static String getCompteIdFromJwt(String token) { return (String) getClaims(token).get("compteId"); }
    public static String getProfessionnelIdFromJwt(String token) { return (String) getClaims(token).get("professionnelId"); }
    public static boolean validateToken(String token) {
        try { Jwts.parserBuilder().setSigningKey(getKey()).build().parseClaimsJws(token); return true; } 
        catch (Exception e) { throw new AuthenticationCredentialsNotFoundException("JWT incorrect ou expiré"); }
    }
    private static Claims getClaims(String token) {
        return Jwts.parserBuilder().setSigningKey(getKey()).build().parseClaimsJws(token).getBody();
    }
    private static Key getKey() {
        byte[] bytes = Decoders.BASE64.decode(JWT_SECRET);
        return Keys.hmacShaKeyFor(bytes);
    }
}
