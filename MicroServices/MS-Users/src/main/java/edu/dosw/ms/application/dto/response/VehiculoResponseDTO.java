package edu.dosw.ms.application.dto.response;

import lombok.Value;

@Value
public class VehiculoResponseDTO {
    String tipo;
    String color;
    String modelo;
    String matricula;
    String fotoUrl;
}