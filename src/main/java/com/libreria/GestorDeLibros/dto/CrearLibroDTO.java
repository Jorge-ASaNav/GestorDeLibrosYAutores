package com.libreria.GestorDeLibros.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CrearLibroDTO {
    private String titulo;
    private String isbn;
    private LocalDate fechaPublicacion;
    private double precio;
    private Integer idAutor;
}
