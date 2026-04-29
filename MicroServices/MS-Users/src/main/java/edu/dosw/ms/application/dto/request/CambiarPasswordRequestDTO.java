package edu.dosw.ms.application.dto.request;

import lombok.Value;

@Value
public class CambiarPasswordRequestDTO {
    Long id;
    String passwordActual;
    String passwordNueva;
}