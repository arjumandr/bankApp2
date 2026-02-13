//package com.bankApp.jwtAuth;
//
//import io.jsonwebtoken.*;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//
//import java.security.Key;
//import java.util.*;
//import java.util.stream.Collectors;
//
//public class JwtUtil {
//
//    private static final String SECRET = "SuperSecretKeyForJwtGenerationSuperSecretKey123!";
//    private static final Key KEY = Keys.hmacShaKeyFor(SECRET.getBytes());
//    private static final long EXPIRATION_MS = 1000 * 60 * 60; // 1 hour
//
//    public static String generateToken(String username, Collection<? extends GrantedAuthority> authorities) {
//        Map<String, Object> claims = new HashMap<>();
//        claims.put("roles", authorities.stream()
//                .map(GrantedAuthority::getAuthority)
//                .collect(Collectors.toList()));
//
//        return Jwts.builder()
//                .setClaims(claims)
//                .setSubject(username)
//                .setIssuedAt(new Date())
//                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_MS))
//                .signWith(KEY)
//                .compact();
//    }
//
//    public static String extractUsername(String token) {
//        return Jwts.parserBuilder()
//                .setSigningKey(KEY)
//                .build()
//                .parseClaimsJws(token)
//                .getBody()
//                .getSubject();
//    }
//
//    public static List<SimpleGrantedAuthority> extractRoles(String token) {
//        Claims claims = Jwts.parserBuilder()
//                .setSigningKey(KEY)
//                .build()
//                .parseClaimsJws(token)
//                .getBody();
//
//        List<String> roles = claims.get("roles", List.class);
//        return roles.stream()
//                .map(SimpleGrantedAuthority::new)
//                .collect(Collectors.toList());
//    }
//
//    public static boolean validateToken(String token, String username) {
//        try {
//            String extractedUser = extractUsername(token);
//            return extractedUser.equals(username) && !isTokenExpired(token);
//        } catch (JwtException e) {
//            return false;
//        }
//    }
//
//    private static boolean isTokenExpired(String token) {
//        Date expiration = Jwts.parserBuilder()
//                .setSigningKey(KEY)
//                .build()
//                .parseClaimsJws(token)
//                .getBody()
//                .getExpiration();
//        return expiration.before(new Date());
//    }
//}
