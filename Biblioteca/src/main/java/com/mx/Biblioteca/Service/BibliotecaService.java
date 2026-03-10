package com.mx.Biblioteca.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mx.Biblioteca.Entity.Biblioteca;
import com.mx.Biblioteca.Repository.BibliotecaRepository;


@Service
public class BibliotecaService {

    private final BibliotecaRepository repo;

    public BibliotecaService(BibliotecaRepository repo) {
        this.repo = repo;
    }

    public List<Biblioteca> listar() {
        return repo.findAll();
    }

    public Biblioteca buscarPorId(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Biblioteca guardar(Biblioteca b) {
        // evitar duplicados por nombre
        if (repo.existsByNombreIgnoreCase(b.getNombre())) {
            throw new IllegalArgumentException("Ya existe una biblioteca con ese nombre");
        }
        return repo.save(b);
    }

    public Biblioteca actualizar(Long id, Biblioteca b) {
        Biblioteca actual = repo.findById(id).orElse(null);
        if (actual == null) return null;

        // Si cambió el nombre, valida duplicado
        if (b.getNombre() != null && !b.getNombre().equalsIgnoreCase(actual.getNombre())) {
            if (repo.existsByNombreIgnoreCase(b.getNombre())) {
                throw new IllegalArgumentException("Ya existe una biblioteca con ese nombre");
            }
        }

        actual.setNombre(b.getNombre());
        actual.setDireccion(b.getDireccion());
        actual.setTelefono(b.getTelefono());

        return repo.save(actual);
    }

    public boolean eliminar(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}