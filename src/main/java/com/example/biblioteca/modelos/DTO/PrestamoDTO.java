package com.example.biblioteca.modelos.DTO;



import java.time.LocalDate;

import com.example.biblioteca.modelos.enums.EstadoPrestamo;
import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

@Data
public class PrestamoDTO {
    private String dniLector;
    private String dniBibliotecario;
    private Long idEjemplar;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaInicio;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaMaxima;

    private Double costo;
    private String estado;
}
