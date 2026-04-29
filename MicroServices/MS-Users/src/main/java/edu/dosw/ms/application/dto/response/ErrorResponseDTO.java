package edu.dosw.ms.application.dto.response;

import lombok.Value;

import java.time.LocalDateTime;

@Value
public class ErrorResponseDTO {
    String mensaje;
    int codigo;
    LocalDateTime timestamp;

    public ErrorResponseDTO(String mensaje, int codigo) {
        this.mensaje = mensaje;
        this.codigo = codigo;
        this.timestamp = LocalDateTime.now();
    }
}