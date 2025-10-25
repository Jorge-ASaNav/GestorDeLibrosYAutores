package com.libreria.GestorDeLibros.mappers;

import com.libreria.GestorDeLibros.dto.AutorDTO;
import com.libreria.GestorDeLibros.modelo.Autor;

public class AutorMapper {

    public static AutorDTO toDTO(Autor autor){
        return AutorDTO.builder()
                .nombre(autor.getNombre())
                .id(autor.getIdautor())
                .email(autor.getEmail())
                .fechaNacimiento(autor.getFechaNacimiento())
                .build();
    }
}
