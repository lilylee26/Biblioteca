package com.mx.Libros.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
@Table(name = "LIBROS")
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El título es obligatorio")
    @Size(min = 2, max = 150, message = "El título debe tener entre 2 y 150 caracteres")
    private String titulo;

    @NotBlank(message = "El ISBN es obligatorio")
    @Size(min = 5, max = 30, message = "El ISBN debe tener entre 5 y 30 caracteres")
    private String isbn;

    private Integer anioPublicacion;

    @Size(max = 120, message = "La editorial no puede exceder 120 caracteres")
    private String editorial;

    // Relaciones lógicas por ID
    @NotNull(message = "autorId es obligatorio")
    private Long autorId;

    @NotNull(message = "bibliotecaId es obligatorio")
    private Long bibliotecaId;


}