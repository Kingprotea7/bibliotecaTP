package com.example.biblioteca.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.biblioteca.modelos.Ejemplar;
import com.example.biblioteca.modelos.Libro;
import com.example.biblioteca.modelos.Prestamo;
import com.example.biblioteca.modelos.Usuario;
import com.example.biblioteca.modelos.DTO.PrestamoDTO;
import com.example.biblioteca.modelos.enums.EstadoEjemplar;
import com.example.biblioteca.modelos.enums.EstadoPrestamo;
import com.example.biblioteca.repositorios.EjemplarRepository;
import com.example.biblioteca.repositorios.PrestamoRepository;
import com.example.biblioteca.repositorios.UsuarioRepository;
import com.example.biblioteca.repositorios.libroRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EjemplarService {

    private final EjemplarRepository ejemplarRepository;
    private final libroRepository libroRepository;
    private final PrestamoRepository prestamoRepository;
    private final UsuarioRepository usuarioRepository;

    public Prestamo registrarPrestamo(PrestamoDTO dto) {

        Ejemplar ejemplar = ejemplarRepository.findById(dto.getIdEjemplar())
                .orElseThrow(() -> new RuntimeException("Ejemplar no encontrado"));

        Usuario lector = usuarioRepository.findByDni(dto.getDniLector())
                .orElseThrow(() -> new RuntimeException("Lector no encontrado con DNI " + dto.getDniLector()));

        Usuario bibliotecario = usuarioRepository.findByDni(dto.getDniBibliotecario())
                .orElseThrow(
                        () -> new RuntimeException("Bibliotecario no encontrado con DNI " + dto.getDniBibliotecario()));

        // CREAR PRÉSTAMO
        Prestamo p = new Prestamo();
        p.setEjemplar(ejemplar);
        p.setLector(lector);
        p.setBibliotecario(bibliotecario);
        p.setFechaInicio(dto.getFechaInicio());
        p.setFechaMaxima(dto.getFechaMaxima());
        p.setCosto(dto.getCosto());
        p.setEstado(EstadoPrestamo.valueOf(dto.getEstado()));

        // SALVAR
        return prestamoRepository.save(p);
    }

    public List<Ejemplar> listar() {
        return ejemplarRepository.findAllWithDetalles();
    }

    public Ejemplar buscarPorId(Long id) {
        return ejemplarRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ejemplar no encontrado"));
    }

    public Ejemplar cambiarEstado(Long id, EstadoEjemplar nuevoEstado) {
        Ejemplar ej = buscarPorId(id);
        ej.setEstado(nuevoEstado);
        return ejemplarRepository.save(ej);
    }

    @Transactional
    public void eliminar(Long id) {
        Ejemplar ejemplar = ejemplarRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ejemplar no encontrado"));

        Libro libro = ejemplar.getLibro();

        ejemplarRepository.delete(ejemplar);

        libro.setStockTotal(libro.getStockTotal() - 1);
        if (ejemplar.getEstado() == EstadoEjemplar.DISPONIBLE) {
            libro.setStockDisponible(libro.getStockDisponible() - 1);
        }

        libroRepository.save(libro);
    }

    public List<Ejemplar> listarPorLibro(Long idLibro) {
        return ejemplarRepository.findByLibroId(idLibro);
    }

    public List<Ejemplar> buscarAvanzado(
            String titulo,
            String isbn,
            String categoria,
            String codigo) {
        return ejemplarRepository.buscarAvanzado(titulo, isbn, categoria, codigo);
    }
}

