package com.libreria.GestorDeLibros.servicio;

import com.libreria.GestorDeLibros.excepciones.AutorNoEncontradoException;
import com.libreria.GestorDeLibros.excepciones.LibroNoEncontradoException;
import com.libreria.GestorDeLibros.excepciones.ListaVaciaException;
import com.libreria.GestorDeLibros.modelo.Autor;
import com.libreria.GestorDeLibros.modelo.Libro;
import com.libreria.GestorDeLibros.repositorio.AutorRepositorio;
import com.libreria.GestorDeLibros.repositorio.LibroRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroServicio implements ILibroServicio{

    private final LibroRepositorio libroRepositorio;

    private final AutorRepositorio autorRepositorio;



    public LibroServicio(LibroRepositorio libroRepositorio,AutorRepositorio autorRepositorio){
        this.libroRepositorio=libroRepositorio;
        this.autorRepositorio=autorRepositorio;
    }

    @Override
    public List<Libro> listarLibros() {
        List<Libro> listarLibros=libroRepositorio.findAll();
        if(listarLibros.isEmpty()){
            throw new ListaVaciaException("No hay registros");
        }
        return listarLibros;
    }

    @Override
    public Optional<Libro> buscarLibroPorId(Integer idLibro) {
        Optional<Libro> libro=libroRepositorio.findById(idLibro);
        return libro;
    }

    @Override
    public Libro agregarLibro(Libro libro,Integer id) {
        if(libroRepositorio.existsByIsbn(libro.getIsbn())){
            throw new IllegalArgumentException("El ISBN ya existe");
        }
        Autor autor=autorRepositorio.findById(id).orElseThrow(()->new AutorNoEncontradoException("No hay autor relacionado"));
        libro.setAutor(autor);
        return libroRepositorio.save(libro);
    }

    @Override
    public Libro actualizarLibro(Integer id,Libro libro) {
        Libro existente=libroRepositorio.findById(id).orElseThrow(()->new LibroNoEncontradoException("No hay libro registrado"));
        if(!existente.getIsbn().equals(libro.getIsbn())&&libroRepositorio.existsByIsbn(libro.getIsbn())){
            throw new IllegalArgumentException("El ISBN ya está usado");
        }
        existente.setTitulo(libro.getTitulo());
        existente.setIsbn(libro.getIsbn());
        existente.setFechaPublicacion(libro.getFechaPublicacion());
        existente.setPrecio(libro.getPrecio());
        existente.setAutor(libro.getAutor());
        return libroRepositorio.save(existente);
    }

    @Override
    public void borrarLibroPorId(Integer id) {
        libroRepositorio.deleteById(id);
    }

    @Override
    public List<Libro> listarLibrosPorAutor(String nombre) {
        List<Libro> listado=libroRepositorio.findByAutor_NombreIgnoreCase(nombre);
        if(listado.isEmpty()){
            throw new ListaVaciaException("No hay libros de dicho autor");
        }
        return listado;
    }

    @Override
    public List<Libro> listaLibrosPorRangoPrecio(double min, double max) {
        return libroRepositorio.findByPrecioBetween(min,max);
    }
}
