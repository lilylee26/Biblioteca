package com.mx.Usuarios.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
@Data
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "USUARIOS")
public class Usuario {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "El nombre es obligatorio")
	@Size(min = 2, max = 120, message = "El nombre debe tener entre 2 y 120 caracteres")
	@Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$", message = "El nombre solo debe contener letras y espacios")
	private String nombre;

	@NotBlank(message = "El email es obligatorio")
	@Email(message = "El email no es válido")
	@Size(max = 120, message = "El email no puede exceder 120 caracteres")
	private String email;

	@NotBlank(message = "El teléfono es obligatorio")
	@Size(min = 7, max = 20, message = "El teléfono debe tener entre 7 y 20 caracteres")
	@Pattern(regexp = "^[0-9+() -]+$", message = "El teléfono solo puede contener números y símbolos + ( ) - espacios")
	private String telefono;

	@NotBlank(message = "La dirección es obligatoria")
	@Size(min = 5, max = 150, message = "La dirección debe tener entre 5 y 150 caracteres")
	private String direccion;

	
}