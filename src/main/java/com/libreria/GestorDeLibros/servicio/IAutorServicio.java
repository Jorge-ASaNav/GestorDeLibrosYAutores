package com.libreria.GestorDeLibros.servicio;

import com.libreria.GestorDeLibros.modelo.Autor;

import java.util.List;
import java.util.Optional;

public interface IAutorServicio {

    public List<Autor> listarAutores();
    public Optional<Autor> buscarAutorPorId(Integer id);
    public Autor agregarAutor(Autor autor);
    public Autor actualizarAutor(Integer id,Autor autor);
    public void borrarAutorPorId(Integer id);
    public List<Autor> buscarPorNombre(String nombre);
}
