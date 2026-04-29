package edu.dosw.ms.application.dto.request;

import lombok.Value;

@Value
public class ActualizarPerfilRequestDTO {
    Long id;
    String nombreCompleto;
    String fotoPerfil;
}