package com.tubiblioteca.biblioteca_api.repository;


import com.tubiblioteca.biblioteca_api.model.Libro;

import java.util.List;
import java.util.Optional;
public interface LibroRepository {
    

    Libro save(Libro libro);

    Optional<Libro> findById(Long id);

    List<Libro> findAll();

    void deleteById(Long id);

    List<Libro> searchByTituloOrAutor(String texto);


}
