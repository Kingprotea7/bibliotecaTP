package com.example.biblioteca.modelos;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "autor")
@Data
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private Boolean activo;

    @ManyToMany(mappedBy = "autores")
    private Set<Libro> libros = new HashSet<>();
}