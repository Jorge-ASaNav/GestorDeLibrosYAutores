package com.libreria.GestorDeLibros.mappers;

import com.libreria.GestorDeLibros.dto.CrearLibroDTO;
import com.libreria.GestorDeLibros.dto.LibroDTO;
import com.libreria.GestorDeLibros.modelo.Autor;
import com.libreria.GestorDeLibros.modelo.Libro;

public class LibroMapper {


    public static Libro fromDTO(CrearLibroDTO dto){

        return Libro.builder()
                .titulo(dto.getTitulo())
                .isbn(dto.getIsbn())
                .fechaPublicacion(dto.getFechaPublicacion())
                .precio(dto.getPrecio())
                .build();

    }

    public static LibroDTO toDTO(Libro libro){
        String nombreAutor=null;
        Integer idAutor=null;
        if(libro.getAutor()!=null){
            nombreAutor=libro.getAutor().getNombre();
            idAutor=libro.getAutor().getIdautor();
        }
        return LibroDTO.builder()
                .idLibro(libro.getIdlibros())
                .isbn(libro.getIsbn())
                .precio(libro.getPrecio())
                .titulo(libro.getTitulo())
                .fechaPublicacion(libro.getFechaPublicacion())
                .nombreAutor(nombreAutor)
                .build();
    }

    public static Libro toEntity(CrearLibroDTO dto, Autor autor){
        return Libro.builder()
                .titulo(dto.getTitulo())
                .precio(dto.getPrecio())
                .isbn(dto.getIsbn())
                .fechaPublicacion(dto.getFechaPublicacion())
                .autor(autor)
                .build();
    }


}
