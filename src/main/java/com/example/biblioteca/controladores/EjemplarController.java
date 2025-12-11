package com.example.biblioteca.controladores;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.biblioteca.modelos.Ejemplar;
import com.example.biblioteca.modelos.Prestamo;
import com.example.biblioteca.modelos.DTO.PrestamoDTO;
import com.example.biblioteca.modelos.enums.EstadoEjemplar;
import com.example.biblioteca.servicios.EjemplarService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/ejemplares")
@RequiredArgsConstructor
public class EjemplarController {
  private final EjemplarService ejemplarService;





    @GetMapping
    public List<Ejemplar> listar() {
        return ejemplarService.listar();
    }

    @GetMapping("/libro/{idLibro}")
    public List<Ejemplar> listarPorLibro(@PathVariable Long idLibro) {
        return ejemplarService.listarPorLibro(idLibro);
    }

    @GetMapping("/{id}")
    public Ejemplar obtener(@PathVariable Long id) {
        return ejemplarService.buscarPorId(id);
    }

    @PutMapping("/{id}/estado")
    public Ejemplar cambiarEstado(
            @PathVariable Long id,
            @RequestBody EstadoEjemplar estado
    ) {
        return ejemplarService.cambiarEstado(id, estado);
    }

   @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        ejemplarService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    public List<Ejemplar> buscar(
            @RequestParam(defaultValue = "") String titulo,
            @RequestParam(defaultValue = "") String isbn,
            @RequestParam(defaultValue = "") String categoria,
            @RequestParam(defaultValue = "") String codigo) {

        return ejemplarService.buscarAvanzado(titulo, isbn, categoria, codigo);
    }

}
