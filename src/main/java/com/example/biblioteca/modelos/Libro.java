package com.example.biblioteca.modelos;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
@Entity
@JsonIgnoreProperties({"ejemplares"}) 
@Table(name = "libro")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    @Column(unique = true)
    private String isbn;

    private Integer anioPublicacion;
    private String descripcion;

    private Integer stockTotal = 0;
    private Integer stockDisponible = 0;

    @OneToMany(mappedBy = "libro")
    @JsonIgnore // ← evita el ciclo Libro → Ejemplar → Libro
    private List<Ejemplar> ejemplares;

    // 🔥 AGREGAR ESTO PARA EVITAR STACKOVERFLOW EN MANY-TO-MANY
    @ManyToMany
    @JoinTable(name = "libro_autor", joinColumns = @JoinColumn(name = "libro_id"), inverseJoinColumns = @JoinColumn(name = "autor_id"))
    @JsonIgnore
    private Set<Autor> autores = new HashSet<>();

    @ManyToMany
    @JoinTable(name = "libro_categoria", joinColumns = @JoinColumn(name = "libro_id"), inverseJoinColumns = @JoinColumn(name = "categoria_id"))
    @JsonIgnore
    private Set<Categoria> categorias = new HashSet<>();
    
    
    
    public void addAutor(Autor autor) {
        autores.add(autor);
    }

    public void removeAutor(Autor autor) {
        autores.remove(autor);
    }

    public void addCategoria(Categoria categoria) {
        categorias.add(categoria);
    }

    public void removeCategoria(Categoria categoria) {
        categorias.remove(categoria);
    }

    public void addEjemplar(Ejemplar ejemplar) {
        ejemplares.add(ejemplar);
        ejemplar.setLibro(this);
    }

    public void removeEjemplar(Ejemplar ejemplar) {
        ejemplares.remove(ejemplar);
        ejemplar.setLibro(null);
    }
}
