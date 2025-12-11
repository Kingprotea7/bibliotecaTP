package com.example.biblioteca.servicios;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.biblioteca.modelos.Categoria;
import com.example.biblioteca.repositorios.CategoriaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public List<Categoria> listar() {
        return categoriaRepository.findAll();
    }


  
    public Categoria guardar(Categoria categoria) {

        return categoriaRepository.save(categoria);
    }

   
    public Categoria obtenerPorId(Long id) {
     
        return categoriaRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Categoría no encontrada con ID: " + id));
    }

    public Categoria actualizar(Long id, Categoria categoriaDetalles) {
 
        Categoria categoriaExistente = categoriaRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Categoría no encontrada para actualizar con ID: " + id));

        categoriaExistente.setNombre(categoriaDetalles.getNombre());
      
        return categoriaRepository.save(categoriaExistente);
    }

    // 5. DELETE (Eliminar una categoría)
    public void eliminar(Long id) {
        
        if (!categoriaRepository.existsById(id)) {
            throw new RuntimeException("Categoría no encontrada para eliminar con ID: " + id);
        }
        categoriaRepository.deleteById(id);
    }
}