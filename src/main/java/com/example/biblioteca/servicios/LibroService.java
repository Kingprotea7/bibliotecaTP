package com.example.biblioteca.servicios;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.biblioteca.modelos.Autor;
import com.example.biblioteca.modelos.Categoria;
import com.example.biblioteca.modelos.Ejemplar;
import com.example.biblioteca.modelos.Libro;
import com.example.biblioteca.modelos.DTO.LibroRequestDTO;
import com.example.biblioteca.modelos.enums.EstadoEjemplar;
import com.example.biblioteca.repositorios.CategoriaRepository;
import com.example.biblioteca.repositorios.EjemplarRepository;
import com.example.biblioteca.repositorios.autorRepository;
import com.example.biblioteca.repositorios.libroRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LibroService {

    private final libroRepository libroRepository;
    private final autorRepository autorRepository;
    private final CategoriaRepository categoriaRepository;
    private final EjemplarRepository ejemplarRepository;
public Ejemplar agregarEjemplar(String isbn) {

        Libro libro = libroRepository.findByIsbn(isbn)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));

        Ejemplar ejemplar = new Ejemplar();
        ejemplar.setCodigo(UUID.randomUUID().toString());
        ejemplar.setEstado(EstadoEjemplar.DISPONIBLE);
        ejemplar.setLibro(libro); 
        ejemplarRepository.save(ejemplar);
        libro.setStockTotal(libro.getStockTotal() + 1);
        libro.setStockDisponible(libro.getStockDisponible() + 1);

        libroRepository.save(libro);

        return ejemplar;
    }
@Transactional
public Libro crearLibro(Libro libro, List<Long> autoresIds, List<Long> categoriasIds) {

  
    libroRepository.findByIsbn(libro.getIsbn())
            .ifPresent(l -> {
                throw new RuntimeException("El libro con este ISBN ya existe. Agregue ejemplares.");
            });


    libro = libroRepository.save(libro);

 
    if (autoresIds != null && !autoresIds.isEmpty()) {
        List<Autor> autores = autorRepository.findAllById(autoresIds);
        if (autores.size() != autoresIds.size()) {
            throw new EntityNotFoundException("Uno o más autores no existen");
        }
        autores.forEach(libro::addAutor);
    }

  
    if (categoriasIds != null && !categoriasIds.isEmpty()) {
        List<Categoria> categorias = categoriaRepository.findAllById(categoriasIds);
        if (categorias.size() != categoriasIds.size()) {
            throw new EntityNotFoundException("Una o más categorías no existen");
        }
        categorias.forEach(libro::addCategoria);
    }

   
    if (libro.getStockTotal() != null && libro.getStockTotal() > 0) {
        for (int i = 0; i < libro.getStockTotal(); i++) {

            Ejemplar ej = new Ejemplar();
            ej.setCodigo(java.util.UUID.randomUUID().toString());
            ej.setEstado(EstadoEjemplar.DISPONIBLE);
            ej.setLibro(libro);

            ejemplarRepository.save(ej);
            libro.getEjemplares().add(ej);
        }

        libro.setStockDisponible(libro.getStockTotal());
    }

    return libroRepository.save(libro);
}


    @Transactional(readOnly = true)
    public List<Libro> listar() {
        return libroRepository.findAll();
    }

   
    @Transactional(readOnly = true)
    public Libro buscar(Long id) {
        return libroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));
    }

 
    @Transactional
    public Libro actualizar(Long id, LibroRequestDTO dto) {

        Libro libro = buscar(id);

        libro.setTitulo(dto.getTitulo());
        libro.setIsbn(dto.getIsbn());
        libro.setAnioPublicacion(dto.getAnioPublicacion());
        libro.setDescripcion(dto.getDescripcion());

        libro.setStockTotal(
                dto.getStockTotal() != null ? dto.getStockTotal() : libro.getStockTotal());

        libro.setStockDisponible(
                dto.getStockDisponible() != null ? dto.getStockDisponible() : libro.getStockDisponible());

     
        libro.getAutores().clear();
        List<Autor> autoresList = autorRepository.findAllById(dto.getAutoresIds());
        if (autoresList.size() != dto.getAutoresIds().size()) {
            throw new RuntimeException("Uno o más autores no existen.");
        }
        autoresList.forEach(libro::addAutor);

 
        libro.getCategorias().clear();
        List<Categoria> categoriasList = categoriaRepository.findAllById(dto.getCategoriasIds());
        if (categoriasList.size() != dto.getCategoriasIds().size()) {
            throw new RuntimeException("Una o más categorías no existen.");
        }
        categoriasList.forEach(libro::addCategoria);

        return libroRepository.save(libro);
    }

  
    @Transactional
    public void eliminar(Long id) {
        Libro libro = buscar(id);

        libro.getAutores().clear();
        libro.getCategorias().clear();

        libroRepository.delete(libro);
    }
}
