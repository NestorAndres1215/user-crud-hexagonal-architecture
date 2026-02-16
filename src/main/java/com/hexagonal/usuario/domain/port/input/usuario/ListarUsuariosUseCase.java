package com.hexagonal.usuario.domain.port.input.usuario;

import com.hexagonal.usuario.domain.model.Usuario;

import java.util.List;

public interface ListarUsuariosUseCase {
    List<Usuario> ejecutar();
}