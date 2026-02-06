// Paquete donde se encuentra el modelo
package com.tubiblioteca.biblioteca_api.model;

// Importaciones para validaciones
import jakarta.validation.constraints.*;

// Importaciones para Swagger
import io.swagger.v3.oas.annotations.media.Schema;

// Descripción del modelo para Swagger
@Schema(description = "Entidad que representa un libro en la biblioteca")
public class Libro {

     // Identificador único del libro
    @Schema(description = "ID único del libro", example = "1")
    private Long id;

     // Título del libro (no puede estar vacío)
    @NotBlank(message = "El título es obligatorio")
    @Size(min = 2, max = 100)
    @Schema(description = "Título del libro", example = "Cien años de soledad")
    private String titulo;

     // Autor del libro (no puede estar vacío)
    @NotBlank(message = "El autor es obligatorio")
    @Size(min = 2, max = 100)
    @Schema(description = "Autor del libro", example = "Gabriel García Márquez")
    private String autor;

       // ISBN obligatorio (no puede estar vacío)
    @NotBlank(message = "El ISBN es obligatorio")
    @Schema(description = "ISBN del libro", example = "9788439720723")
    private String isbn;

      // Año mínimo permitido para la publicación (1500)
      //Usamos Integer en lugar de int para permitir valores nulos
    @Min(value = 1500, message = "El año de publicación no es válido")
    @Schema(description = "Año de publicación", example = "1967")
    private Integer anioPublicacion;

     // Género literario del libro (no puede estar vacío)
    @Schema(description = "Género del libro", example = "Novela")
    private String genero;

     // Estado del libro (Disponible / Prestado)
    @Schema(description = "Estado del libro", example = "Disponible")
    private String estado;

    // GETTERS Y SETTERS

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

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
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

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
} 