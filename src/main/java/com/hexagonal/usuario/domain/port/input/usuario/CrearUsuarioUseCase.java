package com.hexagonal.usuario.domain.port.input.usuario;

import com.hexagonal.usuario.application.dto.usuario.CrearUsuarioRequest;
import com.hexagonal.usuario.application.dto.usuario.UsuarioResponse;
import com.hexagonal.usuario.domain.model.Usuario;

public interface CrearUsuarioUseCase {
    Usuario ejecutar(Usuario usuario);
}