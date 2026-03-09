package com.hectorferreira.literalura.repository;

import com.hectorferreira.literalura.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface LibroRepository extends JpaRepository<Libro, Long> {

    List<Libro> findByIdioma(String idioma);

    List<Libro> findTop10ByOrderByNumeroDescargasDesc();

    // NUEVO: Para verificar si el libro ya existe
    Optional<Libro> findByTituloIgnoreCase(String titulo);
}