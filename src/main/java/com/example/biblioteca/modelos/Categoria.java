package com.example.biblioteca.modelos;



import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "categoria")
@Data
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
      @ManyToMany(mappedBy = "categorias")
    private Set<Libro> libros = new HashSet<>();
}
