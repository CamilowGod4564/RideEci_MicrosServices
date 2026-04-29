package edu.dosw.ms.application.dto.request;


import edu.dosw.ms.domain.valueobjects.Rol;
import lombok.Value;

@Value
public class RegistroRequestDTO {
    String nombreCompleto;
    String email;
    String password;
    String tipoIdentificacion;
    String numeroIdentificacion;
    Rol rol;
    String vehiculoTipo;
    String vehiculoColor;
    String vehiculoModelo;
    String vehiculoMatricula;
    String vehiculoFotoUrl;
}