package com.libreria.GestorDeLibros.servicio;

import com.libreria.GestorDeLibros.dto.AutorDTO;
import com.libreria.GestorDeLibros.dto.LibroDTO;
import com.libreria.GestorDeLibros.mappers.AutorMapper;
import com.libreria.GestorDeLibros.modelo.Autor;
import com.libreria.GestorDeLibros.modelo.Libro;
import com.libreria.GestorDeLibros.repositorio.AutorRepositorio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AutorServicioTest {

    private AutorRepositorio repositorio;
    private AutorServicio servicio;
    @BeforeEach
    void setUp() {
        repositorio=mock(AutorRepositorio.class);
        servicio=new AutorServicio(repositorio);
    }

    @Test
    void listarAutores() {
        Autor autor1=new Autor(1,"jorge","jorge@gmail.com", LocalDate.of(1998,5,8));
        Autor autor2=new Autor(2,"cesar","cesar@gmail.com", LocalDate.of(1998,11,23));
        List<Autor> listaAutores=List.of(autor1,autor2);


        AutorDTO autores1=new AutorDTO(1,"jorge","jorge@gmail.com", LocalDate.of(1998,5,8));
        AutorDTO autores2=new AutorDTO(2,"cesar","cesar@gmail.com", LocalDate.of(1998,11,23));


        List<AutorDTO> listaEsperada=List.of(autores1,autores2);
        when(repositorio.findAll()).thenReturn(listaAutores);

        List<AutorDTO> listaRespuesta=servicio.listarAutores().stream().map(AutorMapper::toDTO).toList();

        assertEquals(listaEsperada,listaRespuesta);

    }

    @Test
    void buscarAutorPorId() {
        Autor autor=new Autor(1,"Jorge","jorge@gmail.com",LocalDate.of(1998,5,8));
        when(repositorio.findById(1)).thenReturn(Optional.of(autor));

        Optional<Autor> respuesta=servicio.buscarAutorPorId(1);

        assertTrue(respuesta.isPresent());
        assertEquals("Jorge",respuesta.get().getNombre());
        assertEquals("jorge@gmail.com",respuesta.get().getEmail());
        assertEquals(LocalDate.of(1998,5,8),respuesta.get().getFechaNacimiento());

    }

    @Test
    void buscarPorNombre() {
        Autor autor1=new Autor(1,"jorge","jorge@gmail.com", LocalDate.of(1998,5,8));
        List<Autor> autores=List.of(autor1);
        when(repositorio.findByNombre("jorge")).thenReturn(autores);

        List<Autor> listaEsperada=List.of(autor1);

        List<Autor> respuesta=servicio.buscarPorNombre("jorge");
        assertEquals(listaEsperada,respuesta);
    }

    @Test
    void agregarAutor() {
        Autor autor1=new Autor(1,"jorge","jorge@gmail.com", LocalDate.of(1998,5,8));
        Autor agregado=new Autor(1,"jorge","jorge@gmail.com", LocalDate.of(1998,5,8));
        when(repositorio.save(autor1)).thenReturn(agregado);

        Autor resultado=servicio.agregarAutor(autor1);

        assertEquals(agregado,resultado);
        verify(repositorio,times(1)).save(autor1);

    }

    @Test
    void actualizarAutor() {
        Autor existente=new Autor(1,"Jorge","jorge@gmail.com",LocalDate.of(1998,5,8));
        Autor actualizado=new Autor(1,"Jorge","jorge1@gmail.com",LocalDate.of(1998,5,8));
        when(repositorio.findById(1)).thenReturn(Optional.of(existente));
        when(repositorio.save(any(Autor.class))).thenReturn(actualizado);
        Autor respuesta=servicio.actualizarAutor(1,actualizado);
        assertEquals(actualizado,respuesta);
        verify(repositorio,times(1)).findById(1);
        verify(repositorio,times(1)).save(any(Autor.class));
    }

    @Test
    void borrarAutorPorId() {
        Autor autor1=new Autor(1,"jorge","jorge@gmail.com", LocalDate.of(1998,5,8));
        doNothing().when(repositorio).deleteById(autor1.getIdautor());
        servicio.borrarAutorPorId(autor1.getIdautor());
        verify(repositorio,times(1)).deleteById(autor1.getIdautor());

    }
}