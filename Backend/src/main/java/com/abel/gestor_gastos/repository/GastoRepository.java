package com.abel.gestor_gastos.repository;

import com.abel.gestor_gastos.dto.CategoriaGastoDTO;
import com.abel.gestor_gastos.dto.GastoDTO;
import com.abel.gestor_gastos.entity.Gasto;
import com.abel.gestor_gastos.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface GastoRepository extends JpaRepository<Gasto, Long> {

    List<Gasto> findByUsuarioEmailAndFechaBetween(String email, LocalDateTime inicio, LocalDateTime fin); // Recuerda mirar esto, que creo que no se esta usando

//    List<Gasto> findByUsuarioIdUsuario(Long id);
    List<Gasto> findByUsuarioEmail(String email);

    // Query para sumar el total por categoria, mes y año
    @Query("SELECT new com.abel.gestor_gastos.dto.CategoriaGastoDTO(c.nombre, SUM(g.monto)) " +
            "FROM Gasto g JOIN g.categoria c " +
            "WHERE g.usuario.email = :email " +
            "AND MONTH(g.fecha) = :mes AND YEAR(g.fecha) = :anio " + // <--- Añadido
            "GROUP BY c.nombre")
    List<CategoriaGastoDTO> obtenerGastosPorCategoria(@Param("email") String email, @Param("mes") int mes, @Param("anio") int anio);

    // Obtener el numero total del mes
    @Query("SELECT SUM(g.monto) FROM Gasto g " +
            "WHERE g.usuario.email = :email " +
            "AND MONTH(g.fecha) = :mes AND YEAR(g.fecha) = :anio")
    Double sumarTotalMensual(@Param("email") String email, @Param("mes") int mes, @Param("anio") int anio);

    @Query("SELECT new com.abel.gestor_gastos.dto.GastoDTO(g.idGasto, g.descripcion, g.monto, g.fecha, c.idCategoria, c.nombre) " +
            "FROM Gasto g JOIN g.categoria c " +
            "WHERE g.usuario.email = :email " +
            "AND MONTH(g.fecha) = :mes AND YEAR(g.fecha) = :anio " +
            "ORDER BY g.fecha DESC")
    List<GastoDTO> findGastosDTOByMes(@Param("email") String email, @Param("mes") int mes, @Param("anio") int anio);

    // buscador por texto
    List<Gasto> findByUsuarioEmailAndDescripcionContainingIgnoreCase(String email, String descripcion);
}
