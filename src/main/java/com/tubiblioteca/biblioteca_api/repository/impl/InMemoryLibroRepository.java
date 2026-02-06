package com.tubiblioteca.biblioteca_api.repository.impl;

import com.tubiblioteca.biblioteca_api.model.Libro;
import com.tubiblioteca.biblioteca_api.repository.LibroRepository;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository

public class InMemoryLibroRepository implements LibroRepository {
    

    private final Map<Long, Libro> libros = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    @Override
    public Libro save(Libro libro) {
        if (libro.getId() == null) {
            libro.setId(idGenerator.incrementAndGet());
        }
        libros.put(libro.getId(), libro);
        return libro;
    }

    @Override
    public Optional<Libro> findById(Long id) {
        return Optional.ofNullable(libros.get(id));
    }

    @Override
    public List<Libro> findAll() {
        return new ArrayList<>(libros.values());
    }

    @Override
    public void deleteById(Long id) {
        libros.remove(id);
    }

    @Override
    public List<Libro> searchByTituloOrAutor(String texto) {
        String filtro = texto.toLowerCase();

        return libros.values().stream()
                .filter(libro ->
                        libro.getTitulo().toLowerCase().contains(filtro) ||
                        libro.getAutor().toLowerCase().contains(filtro)
                )
                .collect(Collectors.toList());
    }
}
