package com.libreria.GestorDeLibros.repositorio;

import com.libreria.GestorDeLibros.modelo.Libro;
import org.springframework.cglib.core.Local;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface LibroRepositorio extends JpaRepository<Libro,Integer> {

    //Consultas personalizadas
    List<Libro> findByPrecioBetween(double precioMinimo,double precioMaximo);

    List<Libro> findByFechaPublicacionAfter(LocalDate fechaPublicacion);

    List<Libro> findByAutor_NombreIgnoreCase(String nombre);

    boolean existsByIsbn(String isbn);
}
