package com.example.biblioteca.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.biblioteca.modelos.Ejemplar;
@Repository
public interface EjemplarRepository extends JpaRepository<Ejemplar, Long> {
}