package com.libreria.GestorDeLibros.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AutorDTO {
    private Integer id;
    private String nombre;
    private String email;
    private LocalDate fechaNacimiento;
}
