package com.abel.gestor_gastos.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ErrorResponseDTO {
    String mensaje;
    int codigo;
    LocalDateTime timestamp;

    public ErrorResponseDTO(String mensaje, int codigo, LocalDateTime timestamp) {
        this.mensaje = mensaje;
        this.codigo = codigo;
        this.timestamp = timestamp;
    }
}
