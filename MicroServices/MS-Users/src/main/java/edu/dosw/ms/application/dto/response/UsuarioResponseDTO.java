package edu.dosw.ms.application.dto.response;


import edu.dosw.ms.domain.valueobjects.Rol;
import lombok.Value;

@Value
public class UsuarioResponseDTO {
    Long id;
    String nombreCompleto;
    String email;
    String tipoIdentificacion;
    String numeroIdentificacion;
    Rol rol;
    String fotoPerfil;
    boolean activo;
    VehiculoResponseDTO vehiculo;
}