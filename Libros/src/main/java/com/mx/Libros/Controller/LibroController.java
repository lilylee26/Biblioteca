package com.mx.Libros.Controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mx.Libros.DTOs.LibroDetalleDTO;
import com.mx.Libros.Entity.Libro;
import com.mx.Libros.Service.LibroService;


@RestController
@RequestMapping("/libros")
//@CrossOrigin
public class LibroController {

    private final LibroService service;

    public LibroController(LibroService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Libro>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable Long id) {
        Libro l = service.buscarPorId(id);
        if (l == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(mensaje("Libro no encontrado"));
        }
        return ResponseEntity.ok(l);
    }

    @PostMapping
    public ResponseEntity<?> guardar(@Valid @RequestBody Libro l) {
        Libro guardado = service.guardar(l);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @Valid @RequestBody Libro l) {
        Libro actualizado = service.actualizar(id, l);
        if (actualizado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(mensaje("Libro no encontrado para actualizar"));
        }
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        boolean eliminado = service.eliminar(id);
        if (!eliminado) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(mensaje("Libro no encontrado para eliminar"));
        }
        return ResponseEntity.ok(mensaje("Libro eliminado correctamente"));
    }

    @GetMapping("/detalle")
    public ResponseEntity<List<LibroDetalleDTO>> listarDetalle() {
        return ResponseEntity.ok(service.listarConDetalles());
    }

    private Map<String, Object> mensaje(String msg) {
        Map<String, Object> r = new HashMap<>();
        r.put("mensaje", msg);
        return r;
    }
}