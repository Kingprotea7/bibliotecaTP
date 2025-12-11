package com.example.biblioteca.servicios;

import java.time.LocalDate;
import java.util.NoSuchElementException;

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

@Service
public class PrestamoService {

    private final UsuarioRepository usuarioRepositorio;
    private final EjemplarRepository ejemplarRepositorio;
    private final PrestamoRepository prestamoRepositorio;
    private final libroRepository libroRepository;

    public PrestamoService(
            UsuarioRepository usuarioRepositorio,
            EjemplarRepository ejemplarRepositorio,
            PrestamoRepository prestamoRepositorio,
            libroRepository libroRepository) {
        this.usuarioRepositorio = usuarioRepositorio;
        this.ejemplarRepositorio = ejemplarRepositorio;
        this.prestamoRepositorio = prestamoRepositorio;
        this.libroRepository = libroRepository;
    }

    public Prestamo guardar(Prestamo prestamo) {
        return prestamoRepositorio.save(prestamo);
    }
    // ---------------------------------------------------------
    @Transactional
    public Prestamo crearPrestamo(
            String dniLector,
            String dniBibliotecario,
            Long idEjemplar,
            LocalDate fechaInicio,
            LocalDate fechaMaxima,
            Double costo,
            String estadoStr) {

        // 1. Buscar lector
        Usuario lector = usuarioRepositorio.findByDni(dniLector)
                .orElseThrow(() -> new RuntimeException("Lector no encontrado"));

        // 2. Buscar bibliotecario
        Usuario bibliotecario = usuarioRepositorio.findByDni(dniBibliotecario)
                .orElseThrow(() -> new RuntimeException("Bibliotecario no encontrado"));

        // 3. Buscar ejemplar
        Ejemplar ejemplar = ejemplarRepositorio.findById(idEjemplar)
                .orElseThrow(() -> new RuntimeException("Ejemplar no encontrado"));

        // 4. Verificar estado
        if (ejemplar.getEstado() == EstadoEjemplar.PRESTADO) {
            throw new RuntimeException("El ejemplar ya está prestado");
        }

        // 5. Crear préstamo
        Prestamo prestamo = new Prestamo();
        prestamo.setLector(lector);
        prestamo.setBibliotecario(bibliotecario);
        prestamo.setEjemplar(ejemplar);

        prestamo.setFechaInicio(fechaInicio);
        prestamo.setFechaMaxima(fechaMaxima);
        prestamo.setFechaDevolucion(null);

        prestamo.setCosto(costo);

        prestamo.setEstado(EstadoPrestamo.valueOf(estadoStr.toUpperCase()));

        // 6. Cambiar el estado del ejemplar
        ejemplar.setEstado(EstadoEjemplar.PRESTADO);
        ejemplar.getLibro().setStockDisponible(
                ejemplar.getLibro().getStockDisponible() - 1);

        // 7. Guardar en BD
        Prestamo guardado = prestamoRepositorio.save(prestamo);
        ejemplarRepositorio.save(ejemplar);
        libroRepository.save(ejemplar.getLibro());

        return guardado;
    }
  
}