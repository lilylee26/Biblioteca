package com.mx.Usuarios.Controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mx.Usuarios.Entity.Usuario;
import com.mx.Usuarios.Service.UsuarioService;

@RestController
@RequestMapping("/usuarios")
//@CrossOrigin
public class UsuarioController {

	private final UsuarioService service;

	public UsuarioController(UsuarioService service) {
		this.service = service;
	}

	@GetMapping
	public ResponseEntity<List<Usuario>> listar() {
		return ResponseEntity.ok(service.listar());
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> buscar(@PathVariable Long id) {
		Usuario u = service.buscarPorId(id);
		if (u == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(mensaje("Usuario no encontrado"));
		}
		return ResponseEntity.ok(u);
	}

	@PostMapping
	public ResponseEntity<?> guardar(@Valid @RequestBody Usuario u) {
		Usuario guardado = service.guardar(u);
		return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> actualizar(@PathVariable Long id, @Valid @RequestBody Usuario u) {
		Usuario actualizado = service.actualizar(id, u);
		if (actualizado == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(mensaje("Usuario no encontrado para actualizar"));
		}
		return ResponseEntity.ok(actualizado);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> eliminar(@PathVariable Long id) {
		boolean eliminado = service.eliminar(id);
		if (!eliminado) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(mensaje("Usuario no encontrado para eliminar"));
		}
		return ResponseEntity.ok(mensaje("Usuario eliminado correctamente"));
	}

	private Map<String, Object> mensaje(String msg) {
		Map<String, Object> r = new HashMap<>();
		r.put("mensaje", msg);
		return r;
	}
}