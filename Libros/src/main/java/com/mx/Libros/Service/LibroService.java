package com.mx.Libros.Service;


import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.mx.Libros.DTOs.AutorDTO;
import com.mx.Libros.DTOs.BibliotecaDTO;
import com.mx.Libros.DTOs.LibroDetalleDTO;
import com.mx.Libros.Entity.Libro;
import com.mx.Libros.Repository.LibroRepository;


@Service
public class LibroService {

    private final LibroRepository repo;
    private final RestTemplate restTemplate;

    // URLs
    private static final String AUTORES_URL = "http://localhost:8002/autores/";
    private static final String BIBLIOTECA_URL = "http://localhost:8001/biblioteca/";

    public LibroService(LibroRepository repo, RestTemplate restTemplate) {
        this.repo = repo;
        this.restTemplate = restTemplate;
    }

    public List<Libro> listar() {
        return repo.findAll();
    }

    public Libro buscarPorId(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Libro guardar(Libro l) {
        if (repo.existsByIsbnIgnoreCase(l.getIsbn())) {
            throw new IllegalArgumentException("Ya existe un libro con ese ISBN");
        }

        // Validación extra: que existan autor y biblioteca (llamadas)
        validarAutorExiste(l.getAutorId());
        validarBibliotecaExiste(l.getBibliotecaId());

        return repo.save(l);
    }

    public Libro actualizar(Long id, Libro l) {
        Libro actual = repo.findById(id).orElse(null);
        if (actual == null) return null;

        // si cambió ISBN, validar duplicado
        if (l.getIsbn() != null && !l.getIsbn().equalsIgnoreCase(actual.getIsbn())) {
            if (repo.existsByIsbnIgnoreCase(l.getIsbn())) {
                throw new IllegalArgumentException("Ya existe un libro con ese ISBN");
            }
        }

        // validar que existan IDs
        validarAutorExiste(l.getAutorId());
        validarBibliotecaExiste(l.getBibliotecaId());

        actual.setTitulo(l.getTitulo());
        actual.setIsbn(l.getIsbn());
        actual.setAnioPublicacion(l.getAnioPublicacion());
        actual.setEditorial(l.getEditorial());
        actual.setAutorId(l.getAutorId());
        actual.setBibliotecaId(l.getBibliotecaId());

        return repo.save(actual);
    }

    public boolean eliminar(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }

    public List<LibroDetalleDTO> listarConDetalles() {
        List<Libro> libros = repo.findAll();
        List<LibroDetalleDTO> salida = new ArrayList<>();

        for (Libro l : libros) {
            LibroDetalleDTO dto = new LibroDetalleDTO();
            dto.setId(l.getId());
            dto.setTitulo(l.getTitulo());
            dto.setIsbn(l.getIsbn());
            dto.setAnioPublicacion(l.getAnioPublicacion());
            dto.setEditorial(l.getEditorial());

            dto.setAutorId(l.getAutorId());
            dto.setBibliotecaId(l.getBibliotecaId());

            AutorDTO autor = obtenerAutor(l.getAutorId());
            BibliotecaDTO biblio = obtenerBiblioteca(l.getBibliotecaId());

            dto.setAutorNombre(autor != null ? autor.getNombre() : "N/A");
            dto.setBibliotecaNombre(biblio != null ? biblio.getNombre() : "N/A");

            salida.add(dto);
        }

        return salida;
    }

    private void validarAutorExiste(Long autorId) {
        if (autorId == null) throw new IllegalArgumentException("autorId es obligatorio");
        AutorDTO autor = obtenerAutor(autorId);
        if (autor == null) throw new IllegalArgumentException("El autor no existe (autorId=" + autorId + ")");
    }

    private void validarBibliotecaExiste(Long bibliotecaId) {
        if (bibliotecaId == null) throw new IllegalArgumentException("bibliotecaId es obligatorio");
        BibliotecaDTO b = obtenerBiblioteca(bibliotecaId);
        if (b == null) throw new IllegalArgumentException("La biblioteca no existe (bibliotecaId=" + bibliotecaId + ")");
    }

    private AutorDTO obtenerAutor(Long autorId) {
        try {
            return restTemplate.getForObject(AUTORES_URL + autorId, AutorDTO.class);
        } catch (Exception e) {
            return null;
        }
    }

    private BibliotecaDTO obtenerBiblioteca(Long bibliotecaId) {
        try {
            return restTemplate.getForObject(BIBLIOTECA_URL + bibliotecaId, BibliotecaDTO.class);
        } catch (Exception e) {
            return null;
        }
    }
}