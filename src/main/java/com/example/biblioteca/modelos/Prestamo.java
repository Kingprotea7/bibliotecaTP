package com.example.biblioteca.modelos;



import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import com.example.biblioteca.modelos.enums.EstadoPrestamo;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "prestamo")
@Data
public class Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fechaInicio;
    private LocalDate fechaMaxima;
    private LocalDate fechaDevolucion;

    private Double costo;

    @Enumerated(EnumType.STRING)
    private EstadoPrestamo estado;

    @ManyToOne
    @JoinColumn(name = "lector_id")
    private Usuario lector;

    @ManyToOne
    @JoinColumn(name = "bibliotecario_id")
    private Usuario bibliotecario;

    @ManyToOne
    @JoinColumn(name = "ejemplar_id")
    private Ejemplar ejemplar;

    @OneToOne(mappedBy = "prestamo", cascade = CascadeType.ALL)
    private Multa multa;
}
