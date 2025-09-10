package com.employee1.employee1.security;

import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.employee1.employee1.config.SecurityContext;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTService {
	
//	 private static final Logger logger = LoggerFactory.getLogger(JWTService.class);
//	 
//	 
//	// Set token validity to 1 minute (in milliseconds)
//	    private static final long JWT_TOKEN_VALIDITY = 60 * 1000;
//	
//	public String generateToken(String username) {
//        Map<String, Object> claims = new HashMap<>();
//        return createToken(claims, username);
//    }
//
//    private String createToken(Map<String, Object> claims, String subject) {
//        long currentTimeMillis = System.currentTimeMillis();
//        Date issuedAt = new Date(currentTimeMillis);
//        Date expirationDate = new Date(currentTimeMillis + JWT_TOKEN_VALIDITY);
//
//        logger.info("Generating token for user: {}, issued at: {}, expires at: {}", 
//            subject, issuedAt, expirationDate);
//
//        return Jwts.builder()
//                .setClaims(claims)
//                .setSubject(subject)
//                .setIssuedAt(issuedAt)
//                .setExpiration(expirationDate)
//                .signWith(getKey(), SignatureAlgorithm.HS256)
//                .compact();
//    }
//
//    private Key getKey() {
//        byte[] byteKeys = Decoders.BASE64.decode(SecurityContext.JWT_KEY);
//        return Keys.hmacShaKeyFor(byteKeys);
//    }
//
//    public boolean validateToken(String token, UserDetails userDetails) {
//        try {
//            final String username = extractUsername(token);
//            boolean isValid = (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
//            
//            if (!isValid) {
//                logger.warn("Token validation failed for user: {}", username);
//                if (isTokenExpired(token)) {
//                    logger.warn("Token is expired");
//                }
//                if (!username.equals(userDetails.getUsername())) {
//                    logger.warn("Username doesn't match");
//                }
//            }
//            
//            return isValid;
//        } catch (ExpiredJwtException ex) {
//            logger.warn("Token expired: {}", ex.getMessage());
//            return false;
//        } catch (JwtException | IllegalArgumentException ex) {
//            logger.warn("Invalid token: {}", ex.getMessage());
//            return false;
//        }
//    }
//
//    private boolean isTokenExpired(String token) {
//        Date expiration = extractExpiration(token);
//        boolean expired = expiration.before(new Date());
//        
//        if (expired) {
//            logger.info("Token expired at: {}, current time: {}", expiration, new Date());
//        }
//        
//        return expired;
//    }
//
//    private Date extractExpiration(String token) {
//        return extractClaim(token, Claims::getExpiration);
//    }
//
//    public String extractUsername(String token) {
//        return extractClaim(token, Claims::getSubject);
//    }
//
//    private <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
//        final Claims claims = extractAllClaims(token);
//        return claimsResolver.apply(claims);
//    }
//
//    private Claims extractAllClaims(String token) {
//        return Jwts.parserBuilder()
//                .setSigningKey(getKey())
//                .build()
//                .parseClaimsJws(token)
//                .getBody();
//    }
//}
	
	
//	public String generateToken(String username) {
//	    Map<String, Object> claims = new HashMap<>();
//	    return createToken(claims, username);
//	}
//
//	private String createToken(Map<String, Object> claims, String subject) {
//	    long expirationTimeMillis = 1000 * 60; // 1 min
//	    Date issuedAt = new Date(System.currentTimeMillis());
//	    Date expirationDate = new Date(System.currentTimeMillis() + expirationTimeMillis);
//
//	    return Jwts.builder()
//	            .setClaims(claims)
//	            .setSubject(subject)
//	            .setIssuedAt(issuedAt)
//	            .setExpiration(expirationDate)
//	            .signWith(getKey(), SignatureAlgorithm.HS256)
//	            .compact();
//	}
//
//	private Key getKey() {
//	    byte[] byteKeys = Decoders.BASE64.decode(SecurityContext.JWT_KEY);
//	    return Keys.hmacShaKeyFor(byteKeys);
//	}
//
//	public boolean validateToken(String token, UserDetails usrDetail) {
//	    try {
//	        final String username = extractUserName(token);
//	        return (username.equals(usrDetail.getUsername()) && !isTokenExpired(token));
//	    } catch (ExpiredJwtException ex) {
//	        // Token is expired
//	        return false;
//	    } catch (JwtException ex) {
//	        // Invalid token
//	        return false;
//	    }
//	}
//
//	private boolean isTokenExpired(String token) {
//	    try {
//	        return extractExpiration(token).before(new Date());
//	    } catch (ExpiredJwtException e) {
//	        return true;
//	    }
//	}
//
//	private Date extractExpiration(String token) {
//	    return extractClaim(token, Claims::getExpiration);
//	}
//
//	private <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
//	    final Claims claims = extractAllClaims(token);
//	    return claimsResolver.apply(claims);
//	}
//
//	private Claims extractAllClaims(String token) {
//	    return Jwts.parserBuilder()
//	            .setSigningKey(getKey())
//	            .build()
//	            .parseClaimsJws(token)
//	            .getBody();
//	}
//
//	public String extractUserName(String token) {
//	    return extractClaim(token, Claims::getSubject);
//	}

	
	
	
    // =========================
    // TOKEN GENERATION
    // =========================
//    public String generateToken(String username) {
//        Map<String, Object> claims = new HashMap<>();
//        claims.put("username", username);
//        return createToken(claims, username);
//    }
//
//    private String createToken(Map<String, Object> claims, String subject) {
//        return Jwts.builder()
//                .setClaims(claims)
//                .setSubject(subject)
//                .setIssuedAt(new Date(System.currentTimeMillis()))
//                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60)) // 10 hours
//                .signWith(getKey())
//                .compact();
//    }
//
//    private Key getKey() {
//        byte[] byteKeys = Decoders.BASE64.decode(SecurityContext.JWT_KEY);
//        return Keys.hmacShaKeyFor(byteKeys);
//    }
//
//    // =========================
//    // CLAIM EXTRACTION
//    // =========================
//    public JwtTokenClaims getclaimedToken(String token) {
//        SecretKey key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(SecurityContext.JWT_KEY));
//
//        JwtParser parser = Jwts.parserBuilder()
//                .setSigningKey(key)
//                .build();
//
//        Claims claims = parser.parseClaimsJws(token).getBody();
//
//        String username = String.valueOf(claims.get("username"));
//        Date expiration = claims.getExpiration();
//
//        JwtTokenClaims jwtTokenClaims = new JwtTokenClaims();
//        jwtTokenClaims.setUsername(username);
//        jwtTokenClaims.setExpiration(expiration);
//
//        return jwtTokenClaims;
//    }

	
	
	
//	================================================================================================================
	
	public JwtTokenClaims getclaimedToken(String token) {
	    SecretKey key = Keys.hmacShaKeyFor(SecurityContext.JWT_KEY.getBytes());

	    JwtParser parser = Jwts.parserBuilder() // FIX: use parserBuilder()
	            .setSigningKey(key)
	            .build();

	    Claims claims = parser
	            .parseClaimsJws(token) // For signed JWT (JWS)
	            .getBody();

	    String username = String.valueOf(claims.get("username"));

	    JwtTokenClaims jwtTokenClaims = new JwtTokenClaims();
	    jwtTokenClaims.setUsername(username);

	    return jwtTokenClaims;
	}
}


//	=============================================================================================================
	

//    @Value("${jwt.secret}")
//    private String secretKey;
//	
//	 private String secretKey="";
//    
//    private JWTService() {
//    	try {
//			KeyGenerator keyGen = KeyGenerator.getInstance("HmacSHA256");
//			SecretKey sk = keyGen.generateKey();
//			secretKey = Base64.getEncoder().encodeToString(sk.getEncoded());
//		} catch (NoSuchAlgorithmException e) {
//			e.printStackTrace();
//		}
//    }

    // =========================
    // TOKEN GENERATION
    // =========================
//    public String generateToken(String username) {
//        Map<String, Object> claims = new HashMap<>();
//        return createToken(claims, username);
//    }
//
//    private String createToken(Map<String, Object> claims, String subject) {
//        return Jwts.builder()
//                .setClaims(claims)
//                .setSubject(subject)
//                .setIssuedAt(new Date(System.currentTimeMillis()))
//                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10)) // 10 hours
//                .signWith(getKey())
//                .compact();
//    }
//
//    private Key getKey() {
//        byte[] byteKeys = Decoders.BASE64.decode(secretKey);
//        return Keys.hmacShaKeyFor(byteKeys);
//    }
//
//    // =========================
//    // EXTRACT USERNAME
//    // =========================
//    public String extractUserName(String token) {
//        return extractClaim(token, Claims::getSubject);
//    }
//
//    // =========================
//    // VALIDATE TOKEN
//    // =========================
//    public boolean validateToken(String token, UserDetails usrDetail) {
//        final String username = extractUserName(token);
//        return (username.equals(usrDetail.getUsername()) && !isTokenExpired(token));
//    }
//
//    // =========================
//    // PRIVATE HELPERS
//    // =========================
//    private boolean isTokenExpired(String token) {
//        return extractExpiration(token).before(new Date());
//    }
//
//    private Date extractExpiration(String token) {
//        return extractClaim(token, Claims::getExpiration);
//    }
//
//    private <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
//        final Claims claims = extractAllClaims(token);
//        return claimsResolver.apply(claims);
//    }
//
//    private Claims extractAllClaims(String token) {
//        return Jwts.parserBuilder()
//                .setSigningKey(getKey())
//                .build()
//                .parseClaimsJws(token)
//                .getBody();
//    }


