package com.hexagonal.usuario.application.dto.usuario;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CrearUsuarioRequest {

    private String username;
    private String password;
    private Long rolId;
    private Long estadoId;
}