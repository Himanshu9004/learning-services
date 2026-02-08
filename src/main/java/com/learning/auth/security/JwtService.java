package com.learning.auth.security;

import com.learning.auth.model.auth.UserAuth;
import com.learning.common.constant.Constants;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {

  @Value("${security.jwt.secret}")
  private String SECRET;

  @Value("${security.jwt.expiration}")
  private long JWT_EXPIRATION;

  public String extractPhoneNumber(String token) {
    return extractClaim(token, Claims::getSubject);
  }

  public Date extractExpiration(String token) {
    return extractClaim(token, Claims::getExpiration);
  }

  public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
    final Claims claims = extractAllClaims(token);
    return claimsResolver.apply(claims);
  }

  private Claims extractAllClaims(String token) {
    return Jwts.parserBuilder().setSigningKey(getSignKey()).build().parseClaimsJws(token).getBody();
  }

  private Boolean isTokenExpired(String token) {
    return extractExpiration(token).before(new Date());
  }

  public Boolean validateToken(String token, String phoneNUmber) {
    final String extractedPhoneNumber = extractPhoneNumber(token);
    return (extractedPhoneNumber.equals(phoneNUmber) && !isTokenExpired(token));
  }

  public String generateToken(final UserAuth user) {
    Map<String, Object> claims = prepareClaims(user);
    return createToken(claims, user.getPhoneNumber());
  }

  private String createToken(Map<String, Object> claims, String phoneNUmber) {
    return Jwts.builder()
        .setClaims(claims)
        .setSubject(phoneNUmber)
        .setIssuedAt(new Date(System.currentTimeMillis()))
        .setExpiration(new Date(System.currentTimeMillis() + JWT_EXPIRATION))
        .signWith(getSignKey(), SignatureAlgorithm.HS256)
        .setHeaderParam("alg", SignatureAlgorithm.HS256)
        .setHeaderParam("typ", "JWT")
        .compact();
  }

  private Key getSignKey() {
    byte[] keyBytes = Decoders.BASE64.decode(SECRET);
    if (keyBytes.length < 32) {
      throw new IllegalArgumentException(
          "JWT secret key must be at least 256 bits (32 bytes) for HS256. Please provide a longer base64-encoded key.");
    }
    return Keys.hmacShaKeyFor(keyBytes);
  }

  private static Map<String, Object> prepareClaims(UserAuth user) {
    final Map<String, Object> claims = new HashMap<>();
    claims.put(Constants.USER_ID, user.getUserId());
    claims.put(Constants.PHONE_NUMBER, user.getPhoneNumber());
    claims.put(Constants.EMAIL, user.getEmail());
    claims.put(Constants.USER_TYPE, user.getUserType());
    return claims;
  }
}
