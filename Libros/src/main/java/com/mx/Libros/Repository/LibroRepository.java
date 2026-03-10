package com.mx.Libros.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.Libros.Entity.Libro;


public interface LibroRepository extends JpaRepository<Libro, Long> {
    boolean existsByIsbnIgnoreCase(String isbn);
}