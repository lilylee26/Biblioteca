package com.mx.Autores.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mx.Autores.Entity.Autor;
import com.mx.Autores.Repository.AutorRepository;

@Service
public class AutorService {

    private final AutorRepository repo;

    public AutorService(AutorRepository repo) {
        this.repo = repo;
    }

    public List<Autor> listar() {
        return repo.findAll();
    }

    public Autor buscarPorId(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Autor guardar(Autor a) {
        if (repo.existsByNombreIgnoreCase(a.getNombre())) {
            throw new IllegalArgumentException("Ya existe un autor con ese nombre");
        }
        return repo.save(a);
    }

    public Autor actualizar(Long id, Autor a) {
        Autor actual = repo.findById(id).orElse(null);
        if (actual == null) return null;

        if (a.getNombre() != null && !a.getNombre().equalsIgnoreCase(actual.getNombre())) {
            if (repo.existsByNombreIgnoreCase(a.getNombre())) {
                throw new IllegalArgumentException("Ya existe un autor con ese nombre");
            }
        }

        actual.setNombre(a.getNombre());
        actual.setNacionalidad(a.getNacionalidad());
        actual.setFechaNacimiento(a.getFechaNacimiento());

        return repo.save(actual);
    }

    public boolean eliminar(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}