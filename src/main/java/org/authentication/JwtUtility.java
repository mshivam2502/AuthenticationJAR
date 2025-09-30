package org.authentication;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.authentication.DTO.ValidationResult;

import java.security.Key;
import java.util.Date;

public class JwtUtility {

    private final Key secretKey = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    public String generateAuthToken(String username, String role){
        return Jwts.builder()
                .setSubject(username)
                .claim("role",role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+86400000)) // 1Day
                .signWith(secretKey)
                .compact();
    }

    public ValidationResult validateAuthToken(String token){
        ValidationResult validationResult = new ValidationResult();
        try{
            Claims tokenBody = Jwts.parserBuilder()
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
            validationResult.setAuthenticated(true);
            validationResult.setUsername(tokenBody.getSubject());
            validationResult.setRole(tokenBody.get("role", String.class));

        }catch (Exception ex){
            validationResult.setAuthenticated(false);
            validationResult.setErrorMessage(ex.getMessage());
        }
        return validationResult;
    }

}
