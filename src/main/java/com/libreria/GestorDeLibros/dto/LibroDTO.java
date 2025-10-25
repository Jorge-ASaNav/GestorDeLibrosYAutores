package com.libreria.GestorDeLibros.dto;

import com.libreria.GestorDeLibros.modelo.Autor;
import lombok.*;

import java.time.LocalDate;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class LibroDTO {
private Integer idLibro;
private String titulo;
private double precio;
private String isbn;
private LocalDate fechaPublicacion;
private String nombreAutor;
}
