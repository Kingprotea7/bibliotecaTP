package com.example.biblioteca.controladores;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.biblioteca.modelos.Ejemplar;
import com.example.biblioteca.modelos.Libro;
import com.example.biblioteca.modelos.DTO.LibroRequestDTO;
import com.example.biblioteca.servicios.LibroService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/libros")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")

public class LibroController {

    private final LibroService libroService;

    @PostMapping("/crear")
    public ResponseEntity<?> crear(@RequestBody LibroRequestDTO dto) {

        try {

            Libro libro = new Libro();
            libro.setTitulo(dto.getTitulo());
            libro.setIsbn(dto.getIsbn());
            libro.setAnioPublicacion(dto.getAnioPublicacion());
            libro.setDescripcion(dto.getDescripcion());

            libro.setStockTotal(dto.getStockTotal() != null ? dto.getStockTotal() : 0);
            libro.setStockDisponible(dto.getStockDisponible() != null ? dto.getStockDisponible() : 0);

            Libro creado = libroService.crearLibro(
                    libro,
                    dto.getAutoresIds(),
                    dto.getCategoriasIds());

            return ResponseEntity.ok(creado);

        } catch (EntityNotFoundException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Error: " + e.getMessage());

        } catch (DataIntegrityViolationException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error: ISBN duplicado o datos inválidos.");

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno: " + e.getMessage());
        }
    }


    @GetMapping
    public ResponseEntity<List<Libro>> listar() {
        return ResponseEntity.ok(libroService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Libro> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(libroService.buscar(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Libro> actualizar(@PathVariable Long id, @RequestBody LibroRequestDTO dto) {
        return ResponseEntity.ok(libroService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        libroService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
    @PostMapping("/{isbn}/ejemplar")
    public ResponseEntity<Ejemplar> agregarEjemplar(@PathVariable String isbn) {
        try {
            Ejemplar ejemplar = libroService.agregarEjemplar(isbn);
            return ResponseEntity.ok(ejemplar);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }
}
