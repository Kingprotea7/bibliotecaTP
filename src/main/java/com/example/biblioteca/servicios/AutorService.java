package com.example.biblioteca.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.biblioteca.modelos.Autor;

@Service
public class AutorService {

    @Autowired
    private com.example.biblioteca.repositorios.autorRepository autorRepository;

    public List<Autor> listar() {
        return autorRepository.findAll();
    }
}
