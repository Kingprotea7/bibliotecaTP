package com.example.biblioteca.modelos.enums;

import com.fasterxml.jackson.annotation.JsonCreator;


public enum TipoUsuario {
    LECTOR,
    BIBLIOTECARIO;

    @JsonCreator
    public static TipoUsuario fromString(String value) {
        return TipoUsuario.valueOf(value.toUpperCase());
    }
}