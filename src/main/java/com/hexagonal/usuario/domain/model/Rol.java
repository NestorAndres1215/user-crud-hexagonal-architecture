package com.hexagonal.usuario.domain.model;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Rol {

    private Long id;
    private String nombre;
}