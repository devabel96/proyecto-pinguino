package com.abel.gestor_gastos.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import java.util.Date;

@Component
public class JwtUtils {
    // Una clave secreta (En produccion se guarda en variables de entorno)
    private String jwtSecret = "esta_es_una_clave_secreta_super_larga_y_segura_para_nuestro_proyecto_de_gastos_1234567890";

    // El token durara 24 horas
    private int jwtExpirationMs = 86400000;

    // 1. METODO PARA CREAR EL TOKEN
    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username) // Guardamos el nombre del usuario
                .setIssuedAt(new Date()) // Fechas de creación
                .setExpiration(new Date((new Date()).getTime() + jwtExpirationMs)) // Fecha de caducidad
                // Usamos .signWith(llave, algoritmo) para evitar líos de Base64
                .signWith(Keys.hmacShaKeyFor(jwtSecret.getBytes()), SignatureAlgorithm.HS512)
                .compact(); // Lo convierte en el String final
    }

    // 2. METODO PARA VALIDAR TOKEN
    public boolean validarToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(Keys.hmacShaKeyFor(jwtSecret.getBytes()))
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            // Aquí podríamos poner logs para saber por qué falló (caducado, corrupto, etc.)
            return false;
        }
    }

    // 3. METODO PARA OBTENER EL USUARIO DEL TOKEN
    public String obtenerUsernameDesdeToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(Keys.hmacShaKeyFor(jwtSecret.getBytes()))
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

}
