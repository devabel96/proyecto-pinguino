package com.abel.gestor_gastos.controller;

import com.abel.gestor_gastos.dto.CategoriaGastoDTO;
import com.abel.gestor_gastos.dto.GastoDTO;
import com.abel.gestor_gastos.dto.ResumenGastoDTO;
import com.abel.gestor_gastos.entity.Gasto;
import com.abel.gestor_gastos.entity.Usuario;
import com.abel.gestor_gastos.service.GastoService;
import com.abel.gestor_gastos.service.UsuarioService;
import org.hibernate.query.named.ResultMementoEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.security.Security;
import java.util.List;

@RestController
@RequestMapping("/gastos")
@CrossOrigin(origins = "*") // para evitar bloqueos de navegador/ postman
public class GastoController {

    private final GastoService gastoService;
    private final UsuarioService usuarioService;

    @Autowired
    public GastoController(GastoService gastoService, UsuarioService usuarioService) {
        this.gastoService = gastoService;
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<Gasto> crearGasto(@RequestBody Gasto gasto, Authentication authentication) {

        // El metodo antes era abierto
//        Gasto nuevoGasto = gastoService.nuevoGasto(gasto);
//        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoGasto);

        // 1. Se extra el email del token (indentidad que ya ha sido validada por el filtro)
        String email = authentication.getName();

        // 2. Se busca al usuario en la base de datos por su email y si no lo encuentra damos una mensaje
        Usuario usuario = usuarioService.buscarPorEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado") );

        // 3. Se vincula la clave al usuario logeado
        gasto.setUsuario(usuario);

        // 4. Guardamos
        Gasto nuevoGasto = gastoService.nuevoGasto(gasto);

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoGasto);
    }

    @GetMapping
    public List<Gasto> listaGastos(Authentication authentication) {
//        return gastoService.listaGastosPorUsuario(idUsuario); Así estaba antes

        // 1. Recordar que tenemos guardado el email en JwAuthenticationFilter
        String email = authentication.getName();

        // 2. Se imprime log para confirmar que el sistema sabe quien soy
        System.out.println("Solicitando gastos: " + email);

        // 3. El servicio se llama usando el email extraído del token
        return gastoService.listaGastosPorUsuario(email);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarGasto(@PathVariable Long id) {
        gastoService.borrarGasto(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> editarGasto(@PathVariable Long id, @RequestBody Gasto detalles) {
        try {
            Gasto gastoActualizado = gastoService.editarGasto(id, detalles);
            return ResponseEntity.ok(gastoActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }

    }

    @GetMapping("/filtro")
    public ResponseEntity<List<GastoDTO>> filtrarPorFecha(
            Authentication authentication,
            @RequestParam("mes") int mes,
            @RequestParam("anio") int anio
    ) {
        // obtenemos el token mediante el email
        String email = authentication.getName();

        List<GastoDTO> resultados = gastoService.listaGastosPorMes(email, mes, anio);

        return ResponseEntity.ok(resultados);
    }

    @GetMapping("/stats")
    public ResponseEntity<List<CategoriaGastoDTO>> otenerEstadisticas(
            Authentication authentication,
            @RequestParam int mes,
            @RequestParam int anio) {

        String email = authentication.getName();

        return ResponseEntity.ok(gastoService.getEstadisticasPorCategoria(email, mes, anio));
    }

    @GetMapping("/resumen")
    public ResponseEntity<ResumenGastoDTO> obtenerResumen(
            Authentication authentication,
            @RequestParam("mes") int mes,
            @RequestParam("anio") int anio) {

        String email = authentication.getName();

        return ResponseEntity.ok(gastoService.obtenerResumenMensual(email, mes, anio));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<GastoDTO>> obtenerGastosPorTexto(
            Authentication authentication,
            @RequestParam("texto") String texto)
    {
        String email = authentication.getName();

        return ResponseEntity.ok(gastoService.busquePorPalabra(email, texto));
    }
}
