package com.example.biblioteca.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.biblioteca.modelos.Autor;

@Service
public class AutorService {

    @Autowired
    private com.example.biblioteca.repositorios.autorRepository autorRepository;

    // Crear autor
    public Autor crearAutor(Autor autor) {
        autor.setActivo(true);
        return autorRepository.save(autor);
    }

    // Listar todos los activos
    public List<Autor> listarActivos() {
        return autorRepository.findByActivoTrue();
    }

    // Editar nombre
    public Autor editarAutor(Long id, String nuevoNombre) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor no encontrado"));
        autor.setNombre(nuevoNombre);
        return autorRepository.save(autor);
    }

    public void activar(Long id) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor no encontrado"));

        autor.setActivo(true);
        autorRepository.save(autor);
    }
    // Desactivar
    public Autor desactivarAutor(Long id) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor no encontrado"));
        autor.setActivo(false);
        return autorRepository.save(autor);
    }

    public List<Autor> listarDesactivados() {
        return autorRepository.findByActivoFalse();
    }
    public void eliminar(Long id) {
      
        if (!autorRepository.existsById(id)) {
            throw new RuntimeException("Autor no encontrado para eliminar con ID: " + id);
        }
        autorRepository.deleteById(id);
    }


}
