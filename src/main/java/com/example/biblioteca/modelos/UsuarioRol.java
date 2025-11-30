package com.example.biblioteca.modelos;

import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name = "usuario_rol")
@Data
public class UsuarioRol {
    @EmbeddedId
    private UsuarioRolId id;

    @ManyToOne
    @MapsId("usuarioId")
    private Usuario usuario;

    @ManyToOne
    @MapsId("rolId")
    private Rol rol;
}