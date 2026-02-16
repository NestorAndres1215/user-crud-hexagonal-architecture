package com.hexagonal.usuario.application.service;

import com.hexagonal.usuario.application.dto.usuario.CrearUsuarioRequest;
import com.hexagonal.usuario.domain.exception.DuplicateResourceException;
import com.hexagonal.usuario.domain.exception.ResourceNotFoundException;
import com.hexagonal.usuario.domain.model.Estado;
import com.hexagonal.usuario.domain.model.Rol;
import com.hexagonal.usuario.domain.model.Usuario;
import com.hexagonal.usuario.domain.port.input.usuario.CrearUsuarioUseCase;
import com.hexagonal.usuario.domain.port.input.usuario.ListarUsuariosUseCase;
import com.hexagonal.usuario.domain.port.output.EstadoRepositoryPort;
import com.hexagonal.usuario.domain.port.output.RolRepositoryPort;
import com.hexagonal.usuario.domain.port.output.UsuarioRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
@RequiredArgsConstructor
public class UsuarioService implements
        CrearUsuarioUseCase,
        ListarUsuariosUseCase {


    private final UsuarioRepositoryPort usuarioRepository;
    private final RolRepositoryPort rolRepository;
    private final EstadoRepositoryPort estadoRepository;

    @Override
    public Usuario ejecutar(Usuario usuario) {

        // Validar que username no exista
        usuarioRepository.findByUsername(usuario.getUsername())
                .ifPresent(u -> {
                    throw new ResourceNotFoundException("El username ya existe");
                });

        if (usuario.getRol() != null && usuario.getRol().getId() != null) {
            Rol rol = rolRepository.findById(usuario.getRol().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Rol no encontrado"));
            usuario.setRol(rol);
        }

        if (usuario.getEstado() != null && usuario.getEstado().getId() != null) {
            Estado estado = estadoRepository.findById(usuario.getEstado().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Estado no encontrado"));
            usuario.setEstado(estado);
        }

        return usuarioRepository.save(usuario);
    }

    @Override
    public List<Usuario> ejecutar() {
        return usuarioRepository.findAll();
    }
}