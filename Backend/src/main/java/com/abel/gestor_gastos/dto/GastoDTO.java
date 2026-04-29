package com.abel.gestor_gastos.dto;

import lombok.Data;


import java.time.LocalDateTime;

@Data
public class GastoDTO {
    private Long idGasto;
    private String descripcion;
    private Double monto;
    private LocalDateTime fecha;
    private Long idCategoria;
    private String nombreCategoria;

    public GastoDTO(Long idGasto, String descripcion, Double monto, LocalDateTime fecha, Long idCategoria, String nombreCategoria) {
        this.idGasto = idGasto;
        this.descripcion = descripcion;
        this.monto = monto;
        this.fecha = fecha;
        this.idCategoria = idCategoria;
        this.nombreCategoria = nombreCategoria;
    }
}
