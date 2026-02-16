package com.hexagonal.usuario.infrastructure.adapter.input.controller;


import com.hexagonal.usuario.application.dto.usuario.CrearUsuarioRequest;
import com.hexagonal.usuario.application.dto.usuario.UsuarioResponse;
import com.hexagonal.usuario.application.mapper.UsuarioMapper;
import com.hexagonal.usuario.domain.model.Usuario;
import com.hexagonal.usuario.domain.port.input.usuario.CrearUsuarioUseCase;
import com.hexagonal.usuario.domain.port.input.usuario.ListarUsuariosUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@Tag(name = "Usuarios", description = "API para gestionar usuarios")
@RequiredArgsConstructor

public class UsuarioController {

    private final CrearUsuarioUseCase crearUsuarioUseCase;
    private final ListarUsuariosUseCase listarUsuariosUseCase;
    private final UsuarioMapper mapper;

    @Operation(summary = "Crear un usuario")
    @PostMapping
    public UsuarioResponse crear(@Valid @RequestBody CrearUsuarioRequest request) {

        Usuario usuario = mapper.toDomain(request);
        usuario = crearUsuarioUseCase.ejecutar(usuario);

        return mapper.toResponse(usuario);
    }


    @Operation(summary = "Listar todos los usuarios")
    @GetMapping
    public List<Usuario> listar() {
        return listarUsuariosUseCase.ejecutar();
    }
}