package com.abel.gestor_gastos.dto;

import lombok.Data;

@Data
public class CategoriaGastoDTO {
    private String nombreCategoria;
    private Double total;

    public CategoriaGastoDTO(String nombreCategoria, Double total) {
        this.nombreCategoria = nombreCategoria;
        this.total = total;
    }
}
