package com.example.biblioteca.controladores;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.biblioteca.modelos.Ejemplar;
import com.example.biblioteca.modelos.Prestamo;
import com.example.biblioteca.modelos.Usuario;
import com.example.biblioteca.modelos.DTO.PrestamoDTO;
import com.example.biblioteca.modelos.enums.EstadoPrestamo;
import com.example.biblioteca.repositorios.EjemplarRepository;
import com.example.biblioteca.repositorios.PrestamoRepository;
import com.example.biblioteca.repositorios.UsuarioRepository;
import com.example.biblioteca.repositorios.libroRepository;
import com.example.biblioteca.servicios.EjemplarService;
import com.example.biblioteca.servicios.PrestamoService;
import com.example.biblioteca.servicios.UsuarioService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/ejemplares")
@RequiredArgsConstructor
public class PrestamoController {

    private final PrestamoService prestamoService;
  private final EjemplarService ejemplarService;
    private final UsuarioService usuarioService;
    private final PrestamoRepository prestamoRepository;
   

    @PostMapping("/prestamo")
    public ResponseEntity<Prestamo> registrarPrestamo(@RequestBody PrestamoDTO dto) {

        Prestamo prestamo = prestamoService.crearPrestamo(
                dto.getDniLector(),
                dto.getDniBibliotecario(),
                dto.getIdEjemplar(),
                dto.getFechaInicio(),
                dto.getFechaMaxima(),
                dto.getCosto(),
                dto.getEstado());

        return ResponseEntity.ok(prestamo);
    }

    
    @GetMapping("/getprestamo")
    public List<Prestamo> listarPrestamos() {
        return prestamoRepository.findAll();
    }
}
