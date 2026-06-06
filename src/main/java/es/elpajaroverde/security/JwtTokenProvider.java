package es.elpajaroverde.security;

import java.security.Key;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtTokenProvider {

	private String secret;

		private long expiration; // 1 hora


	    public JwtTokenProvider(
	            @Value("${app.jwt.secret}") String secret,
	            @Value("${app.jwt.expiration}") long expiration) {
	        this.secret = secret;
	        this.expiration = expiration;
	    }


		private Key getSigningKey() {
			return Keys.hmacShaKeyFor(secret.getBytes());
		}

		public String generateToken(String email) {
			return Jwts.builder().setSubject(email).setIssuedAt(new Date())
					.setExpiration(new Date(System.currentTimeMillis() + expiration)).signWith(getSigningKey()).compact();
		}

		public String extractUsernameFromToken(String token) {
			return Jwts.parserBuilder().setSigningKey(getSigningKey()).build().parseClaimsJws(token).getBody().getSubject();
		}

		public boolean isTokenValid(String token, UserDetails user) {
	        try {
	        	
	        Claims claims = Jwts.parserBuilder()
	                .setSigningKey(getSigningKey())
	                .build()
	                .parseClaimsJws(token)
	                .getBody();

	        String username = claims.getSubject();
	        Date expiration = claims.getExpiration();

	        return username.equals(user.getUsername())
	                && expiration.after(new Date());

	        } catch (JwtException | IllegalArgumentException e) {
	            return false;
	        }
	    }
	
}
