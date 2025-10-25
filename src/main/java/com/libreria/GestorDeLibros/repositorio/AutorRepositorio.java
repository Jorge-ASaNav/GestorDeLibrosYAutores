package com.libreria.GestorDeLibros.repositorio;

import com.libreria.GestorDeLibros.modelo.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AutorRepositorio extends JpaRepository<Autor,Integer> {

    //Consultas personalizadas
    List<Autor> findByNombre(String nombreAutor);
    boolean existsByEmail(String email);
}
