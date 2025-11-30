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
}