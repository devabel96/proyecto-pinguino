package com.abel.gestor_gastos.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor // <--- Esto genera el constructor con todos los campos que usas en el Service
@NoArgsConstructor
public class ResumenGastoDTO {
    private Double totalMes;
    private Long candidadRegistros;
    private List<CategoriaGastoDTO> desglosePorCategoria;
}
