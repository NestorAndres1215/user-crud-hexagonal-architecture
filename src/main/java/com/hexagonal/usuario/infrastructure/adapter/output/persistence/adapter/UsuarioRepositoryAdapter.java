package com.hexagonal.usuario.infrastructure.adapter.output.persistence.adapter;

import com.hexagonal.usuario.domain.model.Usuario;
import com.hexagonal.usuario.domain.port.output.UsuarioRepositoryPort;
import com.hexagonal.usuario.infrastructure.adapter.output.persistence.entity.UsuarioEntity;
import com.hexagonal.usuario.infrastructure.adapter.output.persistence.mapper.UsuarioPersistenceMapper;
import com.hexagonal.usuario.infrastructure.adapter.output.persistence.repository.JpaUsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UsuarioRepositoryAdapter implements UsuarioRepositoryPort {

    private final JpaUsuarioRepository jpaRepository;
    private final UsuarioPersistenceMapper mapper;// inyectamos el mapper actualizado

    // ------------------------------
    // Guardar o crear usuario
    // ------------------------------
    @Override
    public Usuario save(Usuario usuario) {
        UsuarioEntity entity = mapper.toEntity(usuario);
        entity = jpaRepository.save(entity);
        return mapper.toDomain(entity);
    }

    // ------------------------------
    // Listar todos los usuarios
    // ------------------------------
    @Override
    public List<Usuario> findAll() {
        return jpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .toList();
    }

    // ------------------------------
    // Buscar por username
    // ------------------------------
    @Override
    public Optional<Usuario> findByUsername(String username) {
        return jpaRepository.findByUsername(username)
                .map(mapper::toDomain);
    }

    // ------------------------------
    // Buscar por id
    // ------------------------------
    @Override
    public Optional<Usuario> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }


}
