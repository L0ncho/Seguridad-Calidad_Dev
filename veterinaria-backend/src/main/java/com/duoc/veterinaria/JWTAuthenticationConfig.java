package com.duoc.veterinaria;

import io.jsonwebtoken.Jwts;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import static com.duoc.veterinaria.Constants.*;

@Configuration
public class JWTAuthenticationConfig {

    // Método que fabrica el Token
    public String getJWTToken(String username, String rol) {
        
        // 1. Transformamos el rol del usuario en un formato de Autoridad para Spring Security
        List<GrantedAuthority> grantedAuthorities = AuthorityUtils
                .commaSeparatedStringToAuthorityList("ROLE_" + rol);

        // 2. Construimos el Token paso a paso
        String token = Jwts.builder()
                .claim("authorities", grantedAuthorities.stream()
                        .map(GrantedAuthority::getAuthority)
                        .collect(Collectors.toList()))
                .subject(username) // A quién le pertenece el token
                .issuedAt(new Date(System.currentTimeMillis())) // Fecha de creación
                .expiration(new Date(System.currentTimeMillis() + TOKEN_EXPIRATION_TIME)) // Fecha de expiración
                .signWith(getSigningKey(SUPER_SECRET_KEY)) // Lo firmamos con nuestra llave secreta
                .compact();

        // 3. Retornamos el token con la palabra "Bearer " adelante ya que es un estándar de seguridad
        return TOKEN_BEARER_PREFIX + token;
    }
}