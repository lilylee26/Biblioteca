package com.mx.Autores.Controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mx.Autores.Entity.Autor;
import com.mx.Autores.Service.AutorService;


@RestController
@RequestMapping("/autores")
//@CrossOrigin
public class AutorController {

    private final AutorService service;

    public AutorController(AutorService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Autor>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable Long id) {
        Autor a = service.buscarPorId(id);
        if (a == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(mensaje("Autor no encontrado"));
        }
        return ResponseEntity.ok(a);
    }

    @PostMapping
    public ResponseEntity<?> guardar(@Valid @RequestBody Autor a) {
        Autor guardado = service.guardar(a);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @Valid @RequestBody Autor a) {
        Autor actualizado = service.actualizar(id, a);
        if (actualizado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(mensaje("Autor no encontrado para actualizar"));
        }
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        boolean eliminado = service.eliminar(id);
        if (!eliminado) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(mensaje("Autor no encontrado para eliminar"));
        }
        return ResponseEntity.ok(mensaje("Autor eliminado correctamente"));
    }

    private Map<String, Object> mensaje(String msg) {
        Map<String, Object> r = new HashMap<>();
        r.put("mensaje", msg);
        return r;
    }
}