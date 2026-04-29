package com.abel.gestor_gastos.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.Collections;

public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtUtils jwtUtils;

    public JwtAuthenticationFilter(JwtUtils jwtUtils) {
        this.jwtUtils = jwtUtils;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        // 1. obtener el header "Authorization"
        String header = request.getHeader("Authorization");

        // ESTO NOS DIRÁ SI EL TOKEN LLEGA -----------------------------------
        System.out.println("DEBUG: Header recibido -> " + header);

        // 2. verificar si tiene el formato "Bearer <token>"
        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7); // Cortamos Bearer para quedarnos solo con el token

            // 3. Validar el token usando JwtUtils
            if (jwtUtils.validarToken(token)) {
                String username = jwtUtils.obtenerUsernameDesdeToken(token);

                // 4. Si es válido, creamos la autenticación en el contexto de Spring
                UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(username, null, Collections.emptyList());

                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }

        // 5. Continuar con la petición (ir al controlador o al siguiente filtro)
        filterChain.doFilter(request, response);

    }
}
