package com.libreria.GestorDeLibros.servicio;

import com.libreria.GestorDeLibros.dto.AutorDTO;
import com.libreria.GestorDeLibros.dto.LibroDTO;
import com.libreria.GestorDeLibros.mappers.LibroMapper;
import com.libreria.GestorDeLibros.modelo.Autor;
import com.libreria.GestorDeLibros.modelo.Libro;
import com.libreria.GestorDeLibros.repositorio.AutorRepositorio;
import com.libreria.GestorDeLibros.repositorio.LibroRepositorio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LibroServicioTest {

    @Mock
    private AutorRepositorio autorRepositorio;

    @Mock
    private LibroRepositorio repositorio;

    @InjectMocks
    private LibroServicio servicio;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void listarLibros() {
        Autor autor=new Autor(1,"Jorge","jorge@gmail.com",LocalDate.of(1998,5,8));
        Autor autor2=new Autor(2,"Cesar","cesar@gmail.com",LocalDate.of(1998,11,23));

        Libro libro1=new Libro(1,"Coco","4532", LocalDate.of(2005,4,22),350.0,autor);
        Libro libro2=new Libro(2,"Momo","2332", LocalDate.of(2003,2,11),550.0,autor2);
        List<Libro> listaObtenida=List.of(libro1,libro2);

        AutorDTO dto1=new AutorDTO(1,"Jorge","jorge@gmail.com",LocalDate.of(1998,5,8));
        AutorDTO dto2=new AutorDTO(2,"Cesar","cesar@gmail.com",LocalDate.of(1998,11,23));

        Libro ldto1=new Libro(1,"Coco","4532", LocalDate.of(2005,4,22),350.0,autor);
        Libro ldto2=new Libro(2,"Momo","2332", LocalDate.of(2003,2,11),550.0,autor2);

        List<Libro> listaEsperada=List.of(ldto1,ldto2);

        when(repositorio.findAll()).thenReturn(listaEsperada);

        List<Libro> respuesta=servicio.listarLibros();

        assertEquals(listaEsperada,respuesta);

    }

    @Test
    void buscarLibroPorId() {
        Libro libro=new Libro(1,"Coco","4532",LocalDate.of(1998,5,9),350.0);
        when(repositorio.findById(1)).thenReturn(Optional.of(libro));

        Optional<Libro> respuesta=servicio.buscarLibroPorId(1);
        assertTrue(respuesta.isPresent());
        assertEquals("Coco",respuesta.get().getTitulo());
        assertEquals("4532",respuesta.get().getIsbn());
        assertEquals(LocalDate.of(1998,5,9),respuesta.get().getFechaPublicacion());
        assertEquals(350.0,respuesta.get().getPrecio());
    }

    @Test
    void agregarLibro() {
        Autor autor=new Autor(1,"Jorge","jorge@gmail.com",LocalDate.of(1998,5,8));

        Libro libro1=new Libro(1,"Coco","4532", LocalDate.of(2005,4,22),350.0,autor);
        Libro agregado=new Libro(1,"Coco","4532", LocalDate.of(2005,4,22),350.0,autor);
        when(autorRepositorio.findById(1)).thenReturn(Optional.of(autor));
        when(repositorio.save(libro1)).thenReturn(agregado);

        Libro respuesta=servicio.agregarLibro(libro1,1);

        assertEquals(agregado,respuesta);
        verify(repositorio,times(1)).save(libro1);

    }

    @Test
    void actualizarLibro() {
        Autor autor=new Autor(1,"Jorge","jorge@gmail.com",LocalDate.of(1998,5,8));

        Libro existente=new Libro(1,"Coco","4532", LocalDate.of(2005,4,22),350.0,autor);
        Libro actualizado=new Libro(1,"Coco","4531", LocalDate.of(2005,4,22),350.0,autor);
        when(repositorio.findById(1)).thenReturn(Optional.of(existente));
        when(repositorio.save(any(Libro.class))).thenReturn(actualizado);

        Libro respuesta=servicio.actualizarLibro(1,actualizado);
        assertEquals(actualizado,respuesta);
        verify(repositorio,times(1)).findById(1);
        verify(repositorio,times(1)).save(any(Libro.class));
    }

    @Test
    void borrarLibroPorId() {
        Autor autor=new Autor(1,"Jorge","jorge@gmail.com",LocalDate.of(1998,5,8));
        Libro existente=new Libro(1,"Coco","4532", LocalDate.of(2005,4,22),350.0,autor);
        doNothing().when(repositorio).deleteById(1);
        servicio.borrarLibroPorId(1);
        verify(repositorio,times(1)).deleteById(1);

    }

    @Test
    void listarLibrosPorAutor() {

        Autor autor=new Autor(1,"Jorge","jorge@gmail.com",LocalDate.of(1998,5,8));
        Libro libro1=new Libro(1,"Coco","4532", LocalDate.of(2005,4,22),350.0,autor);
        Libro libro2=new Libro(2,"Momoco","4523", LocalDate.of(2005,4,22),350.0,autor);
        List<Libro> libros=List.of(libro1,libro2);
        when(repositorio.findByAutor_NombreIgnoreCase(autor.getNombre())).thenReturn(libros);

        List<Libro> respuesta=servicio.listarLibrosPorAutor("Jorge");

        assertEquals(respuesta,libros);
        verify(repositorio,times(1)).findByAutor_NombreIgnoreCase("Jorge");

    }

    @Test
    void listaLibrosPorRangoPrecio() {
        Autor autor=new Autor(1,"Jorge","jorge@gmail.com",LocalDate.of(1998,5,8));
        Libro libro1=new Libro(1,"Coco","4532", LocalDate.of(2005,4,22),350.0,autor);
        Libro libro2=new Libro(2,"Momoco","4523", LocalDate.of(2005,4,22),350.0,autor);
        List<Libro> libros=List.of(libro1,libro2);
        when(repositorio.findByPrecioBetween(200.0,400.0)).thenReturn(libros);

        List<Libro> respuesta=servicio.listaLibrosPorRangoPrecio(200.0,400.0);

        assertEquals(respuesta,libros);
        verify(repositorio,times(1)).findByPrecioBetween(200.0,400.0);
    }
}