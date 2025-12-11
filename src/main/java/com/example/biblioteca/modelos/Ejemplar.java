package com.example.biblioteca.modelos;
import jakarta.persistence.*;
import lombok.*;
import com.example.biblioteca.modelos.enums.EstadoEjemplar;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import java.util.*;

@Entity
@Table(name = "ejemplar")
@Data
public class Ejemplar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

 

    @Enumerated(EnumType.STRING)
    private EstadoEjemplar estado;
    @Column(name = "codigo")
   
    private String codigo;

    @ManyToOne
    @JoinColumn(name = "id_libro", nullable = false)
    private Libro libro; 

@OneToMany(mappedBy = "ejemplar")
@JsonIgnore   // ← rompe el ciclo Prestamo → Ejemplar → Prestamo
private List<Prestamo> prestamos = new ArrayList<>();


    
}
