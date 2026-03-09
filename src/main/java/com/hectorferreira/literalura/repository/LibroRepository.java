package com.hectorferreira.literalura.repository;

import com.hectorferreira.literalura.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LibroRepository extends JpaRepository<Libro, Long> {

    //buscar libros por su idioma
    List<Libro> findByIdioma(String idioma);
}