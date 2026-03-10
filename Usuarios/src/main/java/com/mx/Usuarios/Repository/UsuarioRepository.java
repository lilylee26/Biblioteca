package com.mx.Usuarios.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.Usuarios.Entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    boolean existsByEmailIgnoreCase(String email);
}