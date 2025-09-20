package com.school.school_management.security;
import io.jsonwebtoken.*;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;
import java.util.Date;
import java.util.Set;
import java.util.stream.Collectors;


@Component
public class JwtUtil {

    @Value("${jwt.secret}") private String secret;
    @Value("${jwt.expiration-ms}") private long expirationMs;

    public String generateToken(String username, Set<String> roles){
        Claims claims = Jwts.claims().setSubject(username);
        claims.put("roles", roles);
        Date now = new Date();
        Date exp = new Date(now.getTime() + expirationMs);
        return Jwts.builder().setClaims(claims).setIssuedAt(now).setExpiration(exp)
                .signWith(io.jsonwebtoken.security.Keys.hmacShaKeyFor(secret.getBytes()))
                .compact();
    }
    public boolean validate(String token){
        try{ Jwts.parserBuilder().setSigningKey(secret.getBytes()).build().parseClaimsJws(token); return true;}
        catch (JwtException e){ return false; }
    }

    public String getUsername(String token){
        return Jwts.parserBuilder().setSigningKey(secret.getBytes()).build().parseClaimsJws(token).getBody().getSubject();
    }

    @SuppressWarnings("unchecked")
    public Set<String> getRoles(String token){
        var map = (java.util.Map<String,Object>) Jwts.parserBuilder().setSigningKey(secret.getBytes()).build().parseClaimsJws(token).getBody().get("roles");
        if(map==null) return java.util.Set.of();
        // roles might be a List depending on serializer
        if(map instanceof java.util.List) return ((java.util.List<String>)map).stream().collect(Collectors.toSet());
        return map.keySet();
    }


}
