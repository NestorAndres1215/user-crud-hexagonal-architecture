package com.hexagonal.usuario.domain.port.output;

import com.hexagonal.usuario.domain.model.Estado;

import java.util.Optional;

public interface EstadoRepositoryPort {
    Optional<Estado> findById(Long id);
}
