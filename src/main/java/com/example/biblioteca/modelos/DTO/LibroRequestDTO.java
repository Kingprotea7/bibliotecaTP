package com.example.biblioteca.modelos.DTO;

import java.util.List;

import lombok.Data;

@Data
public class LibroRequestDTO {
    private String titulo;
    private String isbn;
    private Integer anioPublicacion;
    private String descripcion; 
    private Integer stockTotal; 
    private Integer stockDisponible; 
    private List<Long> autoresIds;
    private List<Long> categoriasIds;
}
