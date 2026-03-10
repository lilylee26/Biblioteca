package com.mx.Biblioteca.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.Biblioteca.Entity.Biblioteca;

public interface BibliotecaRepository extends JpaRepository<Biblioteca, Long> {
	boolean existsByNombreIgnoreCase(String nombre);
}