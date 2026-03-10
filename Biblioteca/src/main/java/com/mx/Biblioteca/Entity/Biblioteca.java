package com.mx.Biblioteca.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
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
@Table(name = "BIBLIOTECA")
public class Biblioteca {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_BIBLIOTECA")
	private Long idBiblioteca;

	@NotBlank(message = "El nombre es obligatorio")
	@Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
	@Column(name = "NOMBRE", nullable = false)
	private String nombre;

	@NotBlank(message = "La dirección es obligatoria")
	@Size(min = 5, max = 150, message = "La dirección debe tener entre 5 y 150 caracteres")
	@Column(name = "DIRECCION")
	private String direccion;

	@NotBlank(message = "El teléfono es obligatorio")
	@Size(min = 7, max = 50, message = "El teléfono debe tener entre 7 y 50 caracteres")
	@Column(name = "TELEFONO")
	private String telefono;

}