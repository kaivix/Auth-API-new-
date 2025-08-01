package com.kaivix.authservice.service;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Date;
@Slf4j
@Component
public class JWTService {
    @Value("${jwt.secret}")
    private String SECRET;
    @Value("${jwt.exptime}")
    private Long EXPTIME;

    //Generate JWT with username
    public String generateToken(String subject, String role){
        return Jwts.builder()
                .setSubject(subject)
                .setIssuedAt(Date.from(Instant.now()))
                .setExpiration(Date.from(Instant.now().plusMillis(EXPTIME)))
                .signWith(SignatureAlgorithm.HS384, SECRET)
                .claim("role", role)
                .compact();
    }

    public String getUsername(String token){
        return Jwts.parser().setSigningKey(SECRET).parseClaimsJws(token).getBody().getSubject();
    }


    public GrantedAuthority getRole(String token){
        GrantedAuthority role = new SimpleGrantedAuthority(Jwts.parser().setSigningKey(SECRET).parseClaimsJws(token).getBody().get("role").toString());
        return role;
    }

    public boolean validateToken(String token){
        try{
            Jwts.parser().setSigningKey(SECRET).parseClaimsJws(token);
            return true;
        }catch (JwtException e){
            log.error(e.getMessage());
        }
        return false;
    }
}
