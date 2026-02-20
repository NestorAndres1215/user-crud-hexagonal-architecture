package com.hexagonal.usuario.infrastructure.persistence.adapter;

import com.hexagonal.usuario.domain.model.Rol;
import com.hexagonal.usuario.domain.port.output.RolRepositoryPort;
import com.hexagonal.usuario.infrastructure.persistence.mapper.RolPersistenceMapper;
import com.hexagonal.usuario.infrastructure.persistence.repository.JpaRolRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RolRepositoryAdapter implements RolRepositoryPort {

    private final JpaRolRepository jpaRepository;
    private final RolPersistenceMapper mapper;


    @Override
    public Optional<Rol> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }
}
