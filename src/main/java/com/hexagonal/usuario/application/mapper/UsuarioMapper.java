package com.hexagonal.usuario.application.mapper;

import com.hexagonal.usuario.application.dto.usuario.CrearUsuarioRequest;
import com.hexagonal.usuario.application.dto.usuario.UsuarioResponse;
import com.hexagonal.usuario.domain.model.Estado;
import com.hexagonal.usuario.domain.model.Rol;
import com.hexagonal.usuario.domain.model.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UsuarioMapper {

    public Usuario toDomain(CrearUsuarioRequest request) {

        Rol rol = Rol.builder()
                .id(request.getRolId())
                .build();

        Estado estado = Estado.builder()
                .id(request.getEstadoId())
                .build();

        return Usuario.builder()
                .username(request.getUsername())
                .password(request.getPassword())
                .rol(rol)
                .estado(estado)
                .build();
    }

    public UsuarioResponse toResponse(Usuario usuario) {

        return UsuarioResponse.builder()
                .id(usuario.getId())
                .username(usuario.getUsername())
                .rol(usuario.getRol().getId())
                .estado(usuario.getEstado().getId())
                .build();
    }
}