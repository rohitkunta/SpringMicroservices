package com.rohitkunta.auth_service.security;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    @Value ( "${jwt.secret}" )
    private String secret;

    @Value ( "${jwt.expiration:86400000}" )
    private long   expiration; // Default 24 hours in milliseconds

    /**
     * Generates a signing key from the secret string
     */
    private SecretKey getSigningKey () {
        return Keys.hmacShaKeyFor( secret.getBytes() );
    }

    /**
     * Extracts the username (subject) from the token
     */
    public String extractUsername ( final String token ) {
        return extractClaim( token, Claims::getSubject );
    }

    /**
     * Extracts the expiration date from the token
     */
    public Date extractExpiration ( final String token ) {
        return extractClaim( token, Claims::getExpiration );
    }

    /**
     * Extracts roles from the token claims
     */
    @SuppressWarnings ( "unchecked" )
    public List<String> extractRoles ( final String token ) {
        final Claims claims = extractAllClaims( token );
        return claims.get( "roles", List.class );
    }

    /**
     * Generic method to extract a specific claim using a resolver function
     */
    public <T> T extractClaim ( final String token, final Function<Claims, T> claimsResolver ) {
        final Claims claims = extractAllClaims( token );
        return claimsResolver.apply( claims );
    }

    /**
     * Parses the token and extracts all claims
     */
    private Claims extractAllClaims ( final String token ) {
        return Jwts.parser().verifyWith( getSigningKey() ).build().parseSignedClaims( token ).getPayload();
    }

    /**
     * Checks if the token has expired
     */
    private Boolean isTokenExpired ( final String token ) {
        return extractExpiration( token ).before( new Date() );
    }

    /**
     * Validates the token by checking expiration
     */
    public Boolean isTokenValid ( final String token ) {
        try {
            return !isTokenExpired( token );
        }
        catch ( final Exception e ) {
            return false;
        }
    }

    /**
     * Validates the token against specific user details
     */
    public Boolean isTokenValid ( final String token, final UserDetails userDetails ) {
        final String username = extractUsername( token );
        return ( username.equals( userDetails.getUsername() ) && !isTokenExpired( token ) );
    }

    /**
     * Generates a JWT token for the given user details
     */
    public String generateToken ( final UserDetails userDetails ) {
        final Map<String, Object> claims = new HashMap<>();
        // Add roles to claims
        final List<String> roles = userDetails.getAuthorities().stream().map( GrantedAuthority::getAuthority ).toList();
        claims.put( "roles", roles );
        return createToken( claims, userDetails.getUsername() );
    }

    /**
     * Creates the JWT token with claims and subject
     */
    private String createToken ( final Map<String, Object> claims, final String subject ) {
        return Jwts.builder().claims( claims ).subject( subject ).issuedAt( new Date( System.currentTimeMillis() ) )
                .expiration( new Date( System.currentTimeMillis() + expiration ) ).signWith( getSigningKey() )
                .compact();
    }

}
