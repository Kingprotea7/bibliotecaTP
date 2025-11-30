package com.example.biblioteca.modelos;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "multa")
@Data
public class Multa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double monto;
    private String descripcion;

    @OneToOne
    @JoinColumn(name = "prestamo_id")
    private Prestamo prestamo;
}
