package edu.dosw.ms.domain.ports.in;

import edu.dosw.ms.application.dto.response.UsuarioResponseDTO;

public interface ObtenerUsuarioUseCasePort {
    UsuarioResponseDTO porId(Long id);
    UsuarioResponseDTO porEmail(String email);
}
