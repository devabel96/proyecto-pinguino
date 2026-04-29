package com.abel.gestor_gastos.repository;

import com.abel.gestor_gastos.dto.CategoriaGastoDTO;
import com.abel.gestor_gastos.dto.GastoDTO;
import com.abel.gestor_gastos.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    @Query("SELECT c FROM Categoria c LEFT JOIN c.usuario u WHERE c.usuario IS NULL OR u.email = :email")
    List<Categoria> findByUsuarioVisible(@Param("email") String email);


}
