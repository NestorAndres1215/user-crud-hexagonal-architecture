package com.hexagonal.usuario.infrastructure.adapter.output.persistence.adapter;

import com.hexagonal.usuario.domain.model.Estado;
import com.hexagonal.usuario.domain.port.output.EstadoRepositoryPort;
import com.hexagonal.usuario.infrastructure.adapter.output.persistence.mapper.EstadoPersistenceMapper;
import com.hexagonal.usuario.infrastructure.adapter.output.persistence.repository.JpaEstadoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class EstadoRepositoryAdapter implements EstadoRepositoryPort {

    private final JpaEstadoRepository jpaRepository;
    private final EstadoPersistenceMapper mapper;

    @Override
    public Optional<Estado> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

}
