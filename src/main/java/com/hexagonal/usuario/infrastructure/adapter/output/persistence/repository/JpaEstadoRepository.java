package com.hexagonal.usuario.infrastructure.adapter.output.persistence.repository;

import com.hexagonal.usuario.infrastructure.adapter.output.persistence.entity.EstadoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaEstadoRepository extends JpaRepository<EstadoEntity, Long> {

    Optional<EstadoEntity> findByNombre(String nombre);
}