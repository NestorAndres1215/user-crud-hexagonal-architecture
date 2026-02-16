package com.hexagonal.usuario.application.dto.usuario;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UsuarioResponse {

    private Long id;
    private String username;
    private Long rol;
    private Long estado;
}