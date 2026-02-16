package com.hexagonal.usuario.infrastructure.adapter.output.persistence.mapper;

import com.hexagonal.usuario.domain.model.Estado;
import com.hexagonal.usuario.domain.model.Rol;
import com.hexagonal.usuario.domain.model.Usuario;
import com.hexagonal.usuario.infrastructure.adapter.output.persistence.entity.EstadoEntity;
import com.hexagonal.usuario.infrastructure.adapter.output.persistence.entity.RolEntity;
import com.hexagonal.usuario.infrastructure.adapter.output.persistence.entity.UsuarioEntity;
import org.springframework.stereotype.Component;

@Component
public class UsuarioPersistenceMapper {

    public UsuarioEntity toEntity(Usuario usuario) {

        RolEntity rolEntity = usuario.getRol() != null ?
                RolEntity.builder().id(usuario.getRol().getId()).build() : null;

        EstadoEntity estadoEntity = usuario.getEstado() != null ?
                EstadoEntity.builder().id(usuario.getEstado().getId()).build() : null;

        return UsuarioEntity.builder()
                .id(usuario.getId())
                .username(usuario.getUsername())
                .password(usuario.getPassword())
                .rol(rolEntity)
                .estado(estadoEntity)
                .build();
    }

    public Usuario toDomain(UsuarioEntity entity) {

        Rol rol = entity.getRol() != null ?
                Rol.builder()
                        .id(entity.getRol().getId())
                        .nombre(entity.getRol().getNombre())
                        .build()
                : null;

        Estado estado = entity.getEstado() != null ?
                Estado.builder()
                        .id(entity.getEstado().getId())
                        .nombre(entity.getEstado().getNombre())
                        .build()
                : null;

        return Usuario.builder()
                .id(entity.getId())
                .username(entity.getUsername())
                .password(entity.getPassword())
                .rol(rol)
                .estado(estado)
                .build();
    }
}