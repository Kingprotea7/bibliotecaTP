package com.example.biblioteca.modelos;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "rol")
@Data
public class Rol {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
}