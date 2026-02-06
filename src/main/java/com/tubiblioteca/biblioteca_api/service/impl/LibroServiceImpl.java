// Paquete de implementación
package com.tubiblioteca.biblioteca_api.service.impl;

import com.tubiblioteca.biblioteca_api.model.Libro;
import com.tubiblioteca.biblioteca_api.repository.LibroRepository;
import com.tubiblioteca.biblioteca_api.service.LibroService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// Marca la clase como un servicio de Spring
@Service
public class LibroServiceImpl implements LibroService {

    // Repositorio para acceso a datos
    private final LibroRepository libroRepository;

    // Inyección por constructor
    public LibroServiceImpl(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    // Crear libro
    @Override
    public Libro crearLibro(Libro libro) {
        // Regla de negocio: estado por defecto
        libro.setEstado("Disponible");
        return libroRepository.save(libro);
    }

     // Obtener todos los libros
    @Override
    public List<Libro> obtenerTodos() {
        return libroRepository.findAll();
    }

     // Obtener por ID
    @Override
    public Libro obtenerPorId(Long id) {
        Optional<Libro> libro = libroRepository.findById(id);
        return libro.orElse(null); // ⬅️ CLAVE
    }

    // Actualizar libro
    @Override
    public Libro actualizarLibro(Long id, Libro libro) {
        Libro existente = obtenerPorId(id);

        if (existente == null) {
            return null;
        }

        existente.setTitulo(libro.getTitulo());
        existente.setAutor(libro.getAutor());
        existente.setIsbn(libro.getIsbn());
        existente.setAnioPublicacion(libro.getAnioPublicacion());
        existente.setGenero(libro.getGenero());
        existente.setEstado(libro.getEstado());

        return libroRepository.save(existente);
    }

    // Eliminar libro
    @Override
    public boolean eliminarLibro(Long id) {
        Libro existente = obtenerPorId(id);

        if (existente == null) {
            return false;
        }

        libroRepository.deleteById(id);
        return true;
    }

    // Buscar libro por título o autor
    @Override
    public List<Libro> buscarPorTituloOAutor(String texto) {
        return libroRepository.searchByTituloOrAutor(texto);
    }
}
 