package com.hexagonal.usuario.infrastructure.adapter.output.persistence.repository;

import com.hexagonal.usuario.infrastructure.adapter.output.persistence.entity.RolEntity;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;

public interface JpaRolRepository extends JpaRepository<RolEntity, Long> {

    Optional<RolEntity> findByNombre(String nombre);
}