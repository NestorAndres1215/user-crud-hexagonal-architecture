package com.hexagonal.usuario.domain.port.output;

import com.hexagonal.usuario.domain.model.Rol;

import java.util.Optional;

public interface RolRepositoryPort {
    Optional<Rol> findById(Long id);

}
