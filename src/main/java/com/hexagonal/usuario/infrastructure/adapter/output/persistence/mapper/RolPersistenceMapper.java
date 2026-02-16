package com.hexagonal.usuario.infrastructure.adapter.output.persistence.mapper;

import com.hexagonal.usuario.domain.model.Rol;
import com.hexagonal.usuario.infrastructure.adapter.output.persistence.entity.RolEntity;
import org.springframework.stereotype.Component;

@Component
public class RolPersistenceMapper {

    // ------------------------------
    // Dominio -> Entity
    // ------------------------------
    public RolEntity toEntity(Rol rol) {
        if (rol == null) return null;

        return RolEntity.builder()
                .id(rol.getId())
                .nombre(rol.getNombre())
                .build();
    }

    // ------------------------------
    // Entity -> Dominio
    // ------------------------------
    public Rol toDomain(RolEntity entity) {
        if (entity == null) return null;

        return Rol.builder()
                .id(entity.getId())
                .nombre(entity.getNombre())
                .build();
    }

    // ------------------------------
    // Actualizar Entity desde Dominio
    // ------------------------------
    public void updateEntityFromDomain(RolEntity entity, Rol rol) {
        if (entity == null || rol == null) return;

        entity.setNombre(rol.getNombre());
    }
}