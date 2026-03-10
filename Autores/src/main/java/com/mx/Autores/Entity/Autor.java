package com.mx.Autores.Entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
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
@Table(name = "AUTORES")
public class Autor {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_AUTOR")
	private Long idAutor;

	@NotBlank(message = "El nombre es obligatorio")
	@Size(min = 3, max = 120, message = "El nombre debe tener entre 3 y 120 caracteres")
	@Column(name = "NOMBRE", nullable = false)
	private String nombre;

	@Size(max = 80, message = "La nacionalidad no puede exceder 80 caracteres")
	@Column(name = "NACIONALIDAD")
	private String nacionalidad;

	@PastOrPresent(message = "La fecha de nacimiento no puede ser futura")
	@Column(name = "FECHA_NACIMIENTO")
	private LocalDate fechaNacimiento;


}
