package edu.dosw.ms.domain.ports.in;


import edu.dosw.ms.application.dto.request.RegistroRequestDTO;
import edu.dosw.ms.application.dto.response.UsuarioResponseDTO;

public interface RegistrarUsuarioUseCasePort {
    UsuarioResponseDTO ejecutar(RegistroRequestDTO request);
}