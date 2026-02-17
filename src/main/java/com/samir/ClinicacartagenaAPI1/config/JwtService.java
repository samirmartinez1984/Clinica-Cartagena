package com.samir.ClinicacartagenaAPI1.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * Servicio para gestionar operaciones relacionadas con JSON Web Tokens (JWT).
 * Se encarga de la generación, validación y extracción de información de los tokens.
 */
@Service
public class JwtService {

    /**
     * Clave secreta para firmar y verificar los tokens JWT.
     * Inyectada desde la propiedad 'jwt.secret' en application.properties.
     */
    @Value("${jwt.secret}")
    private String secretKey;

    /**
     * Duración de la validez de un token JWT en milisegundos.
     * Inyectada desde la propiedad 'jwt.expiration' en application.properties.
     */
    @Value("${jwt.expiration}")
    private Long jwtExpiration;

    /**
     * Extrae el nombre de usuario (email) del token JWT.
     * @param token El token JWT.
     * @return El nombre de usuario (subject del token).
     */
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    /**
     * Genera un token JWT para un usuario sin claims adicionales.
     * @param userDetails Los detalles del usuario para quien se genera el token.
     * @return El token JWT como una cadena.
     */
    public String generateToken(UserDetails userDetails) {
        return generateToken(new HashMap<>(), userDetails);
    }

    /**
     * Genera un token JWT con claims adicionales.
     * La duración del token se configura a través de la propiedad 'jwt.expiration'.
     *
     * @param extraClaims Claims adicionales para añadir al payload del token.
     * @param userDetails Los detalles del usuario.
     * @return El token JWT como una cadena.
     */
    public String generateToken(Map<String, Object> extraClaims, UserDetails userDetails) {
        return Jwts.builder()
                .claims(extraClaims)
                .subject(userDetails.getUsername())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + jwtExpiration))
                .signWith(getSignInKey())
                .compact();
    }

    /**
     * Válida si un token JWT es correcto para un usuario específico.
     * Comprueba que el usuario del token coincida y que el token no haya expirado.
     *
     * @param token El token JWT a validar.
     * @param userDetails Los detalles del usuario a comparar.
     * @return true si el token es válido, false en caso contrario.
     */
    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);
    }

    // --- Métodos de Ayuda (Privados) ---

    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    /**
     * Método genérico para extraer cualquier "claim" (información) del token.
     * @param token El token JWT.
     * @param claimsResolver Una función que especifica qué claim extraer.
     * @return El claim extraído.
     */
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    /**
     * Extrae todos los claims de un token, usando la API moderna de jjwt.
     * Válida la firma en el proceso.
     * @param token El token JWT.
     * @return El conjunto de claims.
     */
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith((SecretKey) getSignInKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    /**
     * Obtiene la clave de firma (Key) a partir de la clave secreta en formato Base64.
     * @return La clave de firma para el algoritmo HMAC-SHA.
     */
    private Key getSignInKey() {
        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }
}
