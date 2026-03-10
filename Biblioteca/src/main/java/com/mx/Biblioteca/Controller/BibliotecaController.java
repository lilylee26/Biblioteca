package com.mx.Biblioteca.Controller;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mx.Biblioteca.Entity.Biblioteca;
import com.mx.Biblioteca.Service.BibliotecaService;


@RestController
@RequestMapping("/biblioteca")
//@CrossOrigin
public class BibliotecaController {

    private final BibliotecaService service;

    public BibliotecaController(BibliotecaService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Biblioteca>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable Long id) {
        Biblioteca b = service.buscarPorId(id);
        if (b == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(mensaje("Biblioteca no encontrada"));
        }
        return ResponseEntity.ok(b);
    }

    @PostMapping
    public ResponseEntity<?> guardar(@Valid @RequestBody Biblioteca b) {
        Biblioteca guardada = service.guardar(b);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @Valid @RequestBody Biblioteca b) {
        Biblioteca actualizada = service.actualizar(id, b);
        if (actualizada == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(mensaje("Biblioteca no encontrada para actualizar"));
        }
        return ResponseEntity.ok(actualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        boolean eliminado = service.eliminar(id);
        if (!eliminado) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(mensaje("Biblioteca no encontrada para eliminar"));
        }
        return ResponseEntity.ok(mensaje("Biblioteca eliminada correctamente"));
    }

    private Map<String, Object> mensaje(String msg) {
        Map<String, Object> r = new HashMap<>();
        r.put("mensaje", msg);
        return r;
    }
}