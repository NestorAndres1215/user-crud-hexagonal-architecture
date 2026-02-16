package com.hexagonal.usuario.infrastructure.adapter.output.persistence.mapper;

import com.hexagonal.usuario.domain.model.Estado;
import com.hexagonal.usuario.infrastructure.adapter.output.persistence.entity.EstadoEntity;
import org.springframework.stereotype.Component;

@Component
public class EstadoPersistenceMapper {

    public EstadoEntity toEntity(Estado estado) {
        if (estado == null) return null;

        return EstadoEntity.builder()
                .id(estado.getId())
                .nombre(estado.getNombre())
                .build();
    }

    public Estado toDomain(EstadoEntity entity) {
        if (entity == null) return null;

        return Estado.builder()
                .id(entity.getId())
                .nombre(entity.getNombre())
                .build();
    }

    public void updateEntityFromDomain(EstadoEntity entity, Estado estado) {
        if (entity == null || estado == null) return;
        entity.setNombre(estado.getNombre());
    }
}
