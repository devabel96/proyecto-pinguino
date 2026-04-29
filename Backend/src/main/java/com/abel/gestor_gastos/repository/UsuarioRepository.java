package com.abel.gestor_gastos.repository;

import com.abel.gestor_gastos.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // metodo que nos permite buscar por email
    Optional<Usuario> findByEmail(String usuario);
}
