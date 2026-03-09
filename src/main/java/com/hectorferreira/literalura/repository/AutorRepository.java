package com.hectorferreira.literalura.repository;

import com.hectorferreira.literalura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface AutorRepository extends JpaRepository<Autor, Long> {

    @Query("SELECT a FROM Autor a WHERE a.fechaDeNacimiento <= :anio AND (a.fechaDeFallecimiento IS NULL OR a.fechaDeFallecimiento >= :anio)")
    List<Autor> buscarAutoresVivosEnAnio(Integer anio);

    Optional<Autor> findFirstByNombreContainingIgnoreCase(String nombre);

    // NUEVO: Para verificar si el autor ya existe antes de guardarlo
    Optional<Autor> findByNombreIgnoreCase(String nombre);
}