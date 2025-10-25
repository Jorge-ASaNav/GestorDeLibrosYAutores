package com.libreria.GestorDeLibros.servicio;

import com.libreria.GestorDeLibros.excepciones.AutorNoEncontradoException;
import com.libreria.GestorDeLibros.excepciones.ListaVaciaException;
import com.libreria.GestorDeLibros.modelo.Autor;
import com.libreria.GestorDeLibros.repositorio.AutorRepositorio;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class AutorServicio implements IAutorServicio{

    private final AutorRepositorio autorRepositorio;

    public AutorServicio(AutorRepositorio autorRepositorio){
        this.autorRepositorio=autorRepositorio;
    }

    @Override
    public List<Autor> listarAutores() {
        List<Autor> listaDeAutores=autorRepositorio.findAll();
        if(listaDeAutores.isEmpty()){
            throw new ListaVaciaException("Momentaneamente no hay registros");
        }
        return listaDeAutores;
    }

    @Override
    public Optional<Autor> buscarAutorPorId(Integer id) {
        Optional<Autor> autor=autorRepositorio.findById(id);
        return autor;
    }

    @Override
    public List<Autor> buscarPorNombre(String nombre) {
        List<Autor> autor=autorRepositorio.findByNombre(nombre);
        if(autor.isEmpty()){
            throw new ListaVaciaException("No hay elementos reconocidos");
        }
        return autor;
    }

    @Override
    public Autor agregarAutor(Autor autor) {
        if(autorRepositorio.existsByEmail(autor.getEmail())){
            throw new IllegalArgumentException("Email ya existente");
        }
        if(autor.getFechaNacimiento().isAfter(LocalDate.now())){
            throw new IllegalArgumentException("La fecha de nacimiento no puede ser futura a hoy");
        }
        return autorRepositorio.save(autor);
    }

    @Override
    public Autor actualizarAutor(Integer id,Autor autor) {
        Autor existente=autorRepositorio.findById(id).orElseThrow(()->new AutorNoEncontradoException("No hay autor registrado"));
        if(!existente.getEmail().equals(autor.getEmail())&&autorRepositorio.existsByEmail(autor.getEmail())){
            throw new IllegalArgumentException("Email ya existente");
        }
        existente.setNombre(autor.getNombre());
        existente.setEmail(autor.getEmail());
        existente.setFechaNacimiento(autor.getFechaNacimiento());
        existente.setLibros(autor.getLibros());
        return autorRepositorio.save(existente);
    }

    @Override
    public void borrarAutorPorId(Integer id) {
        autorRepositorio.deleteById(id);

    }



}
