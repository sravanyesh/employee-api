package com.example.employee.api.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class JwtService {
    final String SECRET="AFDGSFJDFKSJdfjdfjdgjdDGJUTDFDFHdfhdfhdfhRTIURGJDHFHdfysdg";

    public String generateToken(UserDetails userDetails){
        Map<String,Object> claims = new HashMap<>();
        System.out.println("Username "+userDetails.getUsername());
        claims.put("authorities",userDetails.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.joining(",")));
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+900000))
                .signWith(getKey())
                .compact();
    }
    private SecretKey getKey(){
        byte[] b = Decoders.BASE64.decode(SECRET);
        return Keys.hmacShaKeyFor(b);
    }
    private Claims extractallclaims(String token){
        return Jwts.parserBuilder().setSigningKey(getKey()).build().parseClaimsJws(token).getBody();
    }
    private <T> T extractclaims(String token, Function<Claims,T> claimsResolver){
        final Claims claims = extractallclaims(token);
        return claimsResolver.apply(claims);
    }
    public String extractusername(String token){
        return extractclaims(token,Claims::getSubject);
    }
    public Date extractexpiration(String token){
        return extractclaims(token,Claims::getExpiration);
    }
    public boolean validateToken(String token, UserDetails userDetails){
        String user=extractusername(token);
        return user.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }
    private boolean isTokenExpired(String token){
        return extractexpiration(token).before(new Date());
    }
}
