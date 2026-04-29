package com.abel.gestor_gastos.controller;

import com.abel.gestor_gastos.entity.Usuario;
import com.abel.gestor_gastos.security.JwtUtils;
import com.abel.gestor_gastos.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UsuarioService usuarioService;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    @Autowired
    public AuthController(UsuarioService usuarioService, PasswordEncoder passwordEncoder, JwtUtils jwtUtils) {
        this.usuarioService = usuarioService;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
    }

    @PostMapping("/registrar")
    public ResponseEntity<Usuario> registrarUsuario(@RequestBody Usuario usuario) {
        return ResponseEntity.ok(usuarioService.registrarUsuario(usuario));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Usuario loginRequest) {
        Optional<Usuario> usuarioDb = usuarioService.buscarPorEmail(loginRequest.getEmail());

        if (usuarioDb.isPresent()) {

            if (passwordEncoder.matches(loginRequest.getPassword(), usuarioDb.get().getPassword())) {

                String token = jwtUtils.generateToken(loginRequest.getEmail());
                return ResponseEntity.ok(Map.of("token",token));
            }
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciales no validos");
    }

    // Devolvemos el nombre del usuario.
    @GetMapping("/perfil")
    public ResponseEntity<?> datosUsurio(Authentication authentication) {
     String email = authentication.getName();

     Usuario usuario = usuarioService.buscarPorEmail(email)
        .orElseThrow(() -> new RuntimeException("Usuario no encontrado") );

     return ResponseEntity.ok(Map.of("nombre", usuario.getNombre()));
    }
}
