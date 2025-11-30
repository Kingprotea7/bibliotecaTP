package com.example.biblioteca.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.biblioteca.modelos.Ejemplar;
import com.example.biblioteca.modelos.Libro;
import com.example.biblioteca.modelos.enums.EstadoEjemplar;
import com.example.biblioteca.repositorios.EjemplarRepository;
import com.example.biblioteca.repositorios.libroRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EjemplarService {

    @Autowired
private final EjemplarRepository EjemplarRepository;
private final libroRepository libroRepository;
    public List<Ejemplar> listar() {    
        return EjemplarRepository.findAll();
    }

    public Ejemplar buscarPorId(Long id) {
        return EjemplarRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ejemplar no encontrado"));
    }

    public Ejemplar cambiarEstado(Long id, EstadoEjemplar nuevoEstado) {
        Ejemplar ej = buscarPorId(id);
        ej.setEstado(nuevoEstado);
        return EjemplarRepository.save(ej);
    }

   @Transactional
    public void eliminar(Long id) {

        Ejemplar ejemplar = EjemplarRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ejemplar no encontrado"));

        Libro libro = ejemplar.getLibro();

        EjemplarRepository.delete(ejemplar);

        // Ajustar stock del libro
        libro.setStockTotal(libro.getStockTotal() - 1);

        if (ejemplar.getEstado() == EstadoEjemplar.DISPONIBLE) {
            libro.setStockDisponible(libro.getStockDisponible() - 1);
        }

        libroRepository.save(libro);
    }
}
