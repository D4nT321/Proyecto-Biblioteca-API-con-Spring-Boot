// Paquete de servicios
package com.tubiblioteca.biblioteca_api.service;


import com.tubiblioteca.biblioteca_api.model.Libro;

import java.util.List;
// Interfaz que define el contrato del servicio
// LibroService es una interfazde libros. Aquí se declaran los métodos que se
// van a implementar en la clase LibroServiceImpl.
public interface LibroService {

    // Crear un libro
    Libro crearLibro(Libro libro);

    // Obtener todos los libros
    List<Libro> obtenerTodos();

    // Obtener un libro por ID
    Libro obtenerPorId(Long id);

    // Actualizar un libro
    Libro actualizarLibro(Long id, Libro libro);

    // Eliminar un libro
    boolean eliminarLibro(Long id);

    // Buscar por título o autor
    List<Libro> buscarPorTituloOAutor(String texto);


    
}
