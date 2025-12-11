package com.example.biblioteca.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.biblioteca.modelos.Prestamo;

@Repository
public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {
}
