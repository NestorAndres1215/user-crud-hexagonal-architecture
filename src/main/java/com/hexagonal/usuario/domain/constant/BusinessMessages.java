package com.hexagonal.usuario.domain.constant;

public final class BusinessMessages {

    public static final String JUGADOR_YA_EXISTE =
            "El jugador ya existe en el sistema";

    public static final String NOMBRE_OBLIGATORIO =
            "El nombre del jugador es obligatorio";

    public static final String EDAD_INVALIDA =
            "La edad mínima permitida es 18 años";

    public static final String SECUENCIA_INVALIDA =
            "La secuencia generada no es válida";

    private BusinessMessages() {}
}