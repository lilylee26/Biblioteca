package com.mx.Libros.DTOs;

public class LibroDetalleDTO {
    private Long id;
    private String titulo;
    private String isbn;
    private Integer anioPublicacion;
    private String editorial;

    private Long autorId;
    private String autorNombre;

    private Long bibliotecaId;
    private String bibliotecaNombre;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}

	public Integer getAnioPublicacion() {
		return anioPublicacion;
	}

	public void setAnioPublicacion(Integer anioPublicacion) {
		this.anioPublicacion = anioPublicacion;
	}

	public String getEditorial() {
		return editorial;
	}

	public void setEditorial(String editorial) {
		this.editorial = editorial;
	}

	public Long getAutorId() {
		return autorId;
	}

	public void setAutorId(Long autorId) {
		this.autorId = autorId;
	}

	public String getAutorNombre() {
		return autorNombre;
	}

	public void setAutorNombre(String autorNombre) {
		this.autorNombre = autorNombre;
	}

	public Long getBibliotecaId() {
		return bibliotecaId;
	}

	public void setBibliotecaId(Long bibliotecaId) {
		this.bibliotecaId = bibliotecaId;
	}

	public String getBibliotecaNombre() {
		return bibliotecaNombre;
	}

	public void setBibliotecaNombre(String bibliotecaNombre) {
		this.bibliotecaNombre = bibliotecaNombre;
	}
}