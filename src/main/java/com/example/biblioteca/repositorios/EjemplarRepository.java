package com.example.biblioteca.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.biblioteca.modelos.Ejemplar;
import com.example.biblioteca.modelos.enums.EstadoEjemplar;
@Repository
public interface EjemplarRepository extends JpaRepository<Ejemplar, Long> {


    List<Ejemplar> findByLibroId(Long idLibro);

    @Query("""
                        SELECT e FROM Ejemplar e
                        JOIN e.libro l
                        LEFT JOIN l.categorias c
                        WHERE (:titulo = '' OR LOWER(l.titulo) LIKE LOWER(CONCAT('%', :titulo, '%')))
                          AND (:isbn = '' OR LOWER(l.isbn) LIKE LOWER(CONCAT('%', :isbn, '%')))
                          AND (:categoria = '' OR LOWER(c.nombre) LIKE LOWER(CONCAT('%', :categoria, '%')))
                          AND (:codigo = '' OR LOWER(e.codigo) LIKE LOWER(CONCAT('%', :codigo, '%')))
                    """)
    List<Ejemplar> buscarAvanzado(
                    @Param("titulo") String titulo,
                    @Param("isbn") String isbn,
                    @Param("categoria") String categoria,
                    @Param("codigo") String codigo);

List<Ejemplar> findAllByOrderByIdDesc();

@Query("""
        SELECT DISTINCT e FROM Ejemplar e
        JOIN FETCH e.libro l
        LEFT JOIN FETCH l.categorias
        LEFT JOIN FETCH l.autores
    """)
List<Ejemplar> findAllWithDetalles();

}