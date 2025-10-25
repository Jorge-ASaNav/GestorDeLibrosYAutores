package com.libreria.GestorDeLibros.servicio;

import com.libreria.GestorDeLibros.modelo.Libro;

import java.util.List;
import java.util.Optional;

public interface ILibroServicio {
    public List<Libro> listarLibros();
    public Optional<Libro> buscarLibroPorId(Integer idLibro);
    public Libro agregarLibro(Libro libro,Integer id);
    public Libro actualizarLibro(Integer id,Libro libro);
    public void borrarLibroPorId(Integer id);
    public List<Libro> listarLibrosPorAutor(String nombre);
    public List<Libro> listaLibrosPorRangoPrecio(double min,double max);
}
