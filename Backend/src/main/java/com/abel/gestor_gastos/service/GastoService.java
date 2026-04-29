package com.abel.gestor_gastos.service;

import com.abel.gestor_gastos.dto.CategoriaGastoDTO;
import com.abel.gestor_gastos.dto.GastoDTO;
import com.abel.gestor_gastos.dto.ResumenGastoDTO;
import com.abel.gestor_gastos.entity.Gasto;
import com.abel.gestor_gastos.entity.Usuario;
import com.abel.gestor_gastos.exception.ResourceNotFoundException;
import com.abel.gestor_gastos.repository.GastoRepository;
import org.hibernate.boot.model.source.spi.IdentifierSource;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.YearMonth;
import java.util.List;


@Service
public class GastoService {

    private final GastoRepository gastoRepository;

    @Autowired
    public GastoService(GastoRepository gastoRepository) {
        this.gastoRepository = gastoRepository;
    }

    // metodo para crear gasto
    public Gasto nuevoGasto(Gasto gasto) {
        return gastoRepository.save(gasto);
    }

    // metodo para listar todos los gastos asociados a un usuario
    public List<Gasto> listaGastosPorUsuario(String email) {
//        return gastoRepository.findByUsuarioIdUsuario(idUSuario); Asi estaba antes
        return gastoRepository.findByUsuarioEmail(email); // ahora Spring busca los gastos relacionando el email
    }

    // filtro por fecha
    public List<GastoDTO> listaGastosPorMes(String email, int mes, int anio) {
        return gastoRepository.findGastosDTOByMes(email, mes, anio);
    }


    // metodo para eliminar gasto
    public void borrarGasto(Long id) {
        // 1. Verificamos si existe antes de intentar borrar
        if (!gastoRepository.existsById(id)) {
            // 2.  Su no existe lanzamos la excepción
            throw new ResourceNotFoundException("No se puede eliminar: El gasto con ID: " + id + " no existe");
        }


        gastoRepository.deleteById(id);
    }

    // metodo para editar gasto
    public Gasto editarGasto(Long id, Gasto detallesActualizados) {
        Gasto gastoExistente = gastoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se puede editar: El gasto con ID: " + id + " no existe"));

        gastoExistente.setDescripcion(detallesActualizados.getDescripcion());
        gastoExistente.setMonto(detallesActualizados.getMonto());
        gastoExistente.setFecha(detallesActualizados.getFecha());
        gastoExistente.setCategoria(detallesActualizados.getCategoria());

        return gastoRepository.save(gastoExistente);
    }

    // empaquetado DTO
    public List<CategoriaGastoDTO> getEstadisticasPorCategoria(String email, int mes, int anio) {
        return gastoRepository.obtenerGastosPorCategoria(email, mes, anio);
    }

    public ResumenGastoDTO obtenerResumenMensual(String email, int mes, int anio) {
        // calculamos el total del mes
        Double total = gastoRepository.sumarTotalMensual(email, mes, anio);

        // metodo para saber la cantidad de gastos
        int cantidad = gastoRepository.findGastosDTOByMes(email, mes, anio).size();

        // Sacamos el desglose por categoria
        List<CategoriaGastoDTO> desglose = gastoRepository.obtenerGastosPorCategoria(email, mes , anio);

        return new ResumenGastoDTO(
                total != null ? total : 0.0,
                (long) cantidad, desglose);
    }

    // metodo que busca por palabras
    public List<GastoDTO> busquePorPalabra(String email, String palabra) {

        List<Gasto> gastosEncontrados = gastoRepository.findByUsuarioEmailAndDescripcionContainingIgnoreCase(email, palabra);

        return gastosEncontrados.stream()
                .map(g -> new GastoDTO(
                       g.getIdGasto(),
                       g.getDescripcion(),
                       g.getMonto(),
                       g.getFecha(),
                       g. getCategoria().getIdCategoria(),
                        g.getCategoria().getNombre()))
                .toList();
    }
}
