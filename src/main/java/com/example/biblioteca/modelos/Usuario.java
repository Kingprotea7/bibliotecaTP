package com.example.biblioteca.modelos;
import jakarta.persistence.*;
import lombok.*;
import com.example.biblioteca.modelos.enums.TipoUsuario;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.*;

@Entity
@Table(name = "usuario")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Column(unique = true, nullable = false)
    private String dni;

    @Column(unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    private TipoUsuario tipoUsuario;

    @OneToMany(mappedBy = "usuario")
    private Set<UsuarioRol> roles; // apunta a la entidad UsuarioRol, no a UsuarioRolId

  @OneToMany(mappedBy = "lector")
@JsonIgnore
private List<Prestamo> prestamosSolicitados = new ArrayList<>();

@OneToMany(mappedBy = "bibliotecario")
@JsonIgnore
private List<Prestamo> prestamosAtendidos = new ArrayList<>();

}
