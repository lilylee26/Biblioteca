package com.mx.Autores.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.Autores.Entity.Autor;

public interface AutorRepository extends JpaRepository<Autor, Long> {
    boolean existsByNombreIgnoreCase(String nombre);
}