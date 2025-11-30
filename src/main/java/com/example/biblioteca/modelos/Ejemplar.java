package com.example.biblioteca.modelos;
import jakarta.persistence.*;
import lombok.*;
import com.example.biblioteca.modelos.enums.EstadoEjemplar;
import com.fasterxml.jackson.annotation.JsonBackReference;

import java.util.*;

@Entity
@Table(name = "ejemplar")
@Data
public class Ejemplar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String codigo;

    @Enumerated(EnumType.STRING)
    private EstadoEjemplar estado;

@JsonBackReference
@ManyToOne
@JoinColumn(name = "id_libro", nullable = false)
private Libro libro;

    @OneToMany(mappedBy = "ejemplar")
    private List<Prestamo> prestamos = new ArrayList<>();
}
