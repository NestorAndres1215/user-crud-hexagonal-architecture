package com.hexagonal.usuario.domain.port.output;

import com.hexagonal.usuario.domain.model.Usuario;

import java.util.*;

public interface UsuarioRepositoryPort {

    Usuario save(Usuario usuario);

    List<Usuario> findAll();

    Optional<Usuario> findByUsername(String username);

    Optional<Usuario> findById(Long id);
}