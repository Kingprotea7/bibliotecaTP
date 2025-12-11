package com.example.biblioteca.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.biblioteca.modelos.Autor;
@Repository
public interface autorRepository extends JpaRepository<Autor, Long> {
 
    List<Autor> findByActivoTrue();
    


    List<Autor> findByActivoFalse();
}