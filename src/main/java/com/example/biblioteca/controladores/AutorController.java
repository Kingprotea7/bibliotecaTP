package com.example.biblioteca.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.biblioteca.modelos.Autor;
import com.example.biblioteca.servicios.AutorService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/autores")
@RequiredArgsConstructor
public class AutorController {

    @Autowired
    private AutorService autorService;


    @PostMapping
    public Autor crear(@RequestBody Autor autor) {
        return autorService.crearAutor(autor);
    }

    @GetMapping
    public List<Autor> listarActivos() {
        return autorService.listarActivos();
    }

    
    @GetMapping("/desactivados")
    public List<Autor> listarDesactivados() {
        return autorService.listarDesactivados();
    }

    
    @PutMapping("/{id}")
    public Autor editar(@PathVariable Long id, @RequestBody Autor autor) {
        return autorService.editarAutor(id, autor.getNombre());
    }

  
    @PutMapping("/{id}/desactivar")
    public Autor desactivar(@PathVariable Long id) {
        return autorService.desactivarAutor(id);
    }

    @PutMapping("/{id}/activar")
    public void activar(@PathVariable Long id) {
        autorService.activar(id);
    }

    // Eliminar (definitivo)
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        autorService.eliminar(id);
    }


}