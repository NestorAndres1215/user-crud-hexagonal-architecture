package com.hexagonal.usuario.domain.model;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Estado {

    private Long id;
    private String nombre;
}