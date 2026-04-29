package com.abel.gestor_gastos.controller;

import com.abel.gestor_gastos.entity.Categoria;
import com.abel.gestor_gastos.entity.Usuario;
import com.abel.gestor_gastos.repository.CategoriaRepository;
import com.abel.gestor_gastos.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {


    private final CategoriaRepository categoriaRepository;
    private final UsuarioService usuarioService;

    @Autowired
    public CategoriaController(CategoriaRepository categoriaRepository, UsuarioService usuarioService) {
        this.categoriaRepository = categoriaRepository;
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<Categoria> crearCategoria(@RequestBody Categoria categoria) {

        // Extraemos el email del usuario
        String email = org.springframework.security.core.context.SecurityContextHolder
                .getContext().getAuthentication().getName();

        // Buscamos al usuario por su email
        Usuario usuarioEnconrado = usuarioService.buscarPorEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));


        // Asignamos la categoria al usuario
        categoria.setUsuario(usuarioEnconrado);

        // La categoría es personalizada
        categoria.setEsPersonalizada(true);

        Categoria guardada = categoriaRepository.save(categoria);


        return ResponseEntity.ok(guardada);
    }

    @GetMapping
    public ResponseEntity<List<Categoria>> obtenerCategorias() {
        String email = org.springframework.security.core.context.SecurityContextHolder
                .getContext().getAuthentication().getName();

        // System.out.println("DEBUG: El email extraído del token es: " + email);

        List<Categoria> listaCategorias = categoriaRepository.findByUsuarioVisible(email);

        return ResponseEntity.ok(listaCategorias);
    }



}
