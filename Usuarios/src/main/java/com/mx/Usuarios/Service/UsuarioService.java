package com.mx.Usuarios.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mx.Usuarios.Entity.Usuario;
import com.mx.Usuarios.Repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository repo;

    public UsuarioService(UsuarioRepository repo) {
        this.repo = repo;
    }

    public List<Usuario> listar() {
        return repo.findAll();
    }

    public Usuario buscarPorId(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Usuario guardar(Usuario u) {
        if (repo.existsByEmailIgnoreCase(u.getEmail())) {
            throw new IllegalArgumentException("Ya existe un usuario con ese email");
        }
        return repo.save(u);
    }

    public Usuario actualizar(Long id, Usuario u) {
        Usuario actual = repo.findById(id).orElse(null);
        if (actual == null) return null;

        // Si cambia email, validar duplicado
        if (u.getEmail() != null && !u.getEmail().equalsIgnoreCase(actual.getEmail())) {
            if (repo.existsByEmailIgnoreCase(u.getEmail())) {
                throw new IllegalArgumentException("Ya existe un usuario con ese email");
            }
        }

        actual.setNombre(u.getNombre());
        actual.setEmail(u.getEmail());
        actual.setTelefono(u.getTelefono());
        actual.setDireccion(u.getDireccion());

        return repo.save(actual);
    }

    public boolean eliminar(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}