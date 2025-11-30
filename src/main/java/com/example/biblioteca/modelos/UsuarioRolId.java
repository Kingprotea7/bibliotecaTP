package com.example.biblioteca.modelos;


import java.io.Serializable;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioRolId implements Serializable {
    private Long usuarioId;
    private Long rolId;
}
