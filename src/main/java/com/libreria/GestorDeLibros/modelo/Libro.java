package com.libreria.GestorDeLibros.modelo;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@Table(name="libros")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idlibros;

    @NotBlank
    private String titulo;

    @NotBlank
    @Column(unique = true)
    private String isbn;


    @Past
    @Column(name="fechaPublicacion")
    private LocalDate fechaPublicacion;

    @NotNull
    @PositiveOrZero
    private double precio;

    @ManyToOne
    @JoinColumn(name="idautor")
    private Autor autor;

    public Libro(Integer idlibros,String titulo,String isbn,LocalDate fechaPublicacion,double precio){
        this.idlibros=idlibros;
        this.titulo=titulo;
        this.isbn=isbn;
        this.fechaPublicacion=fechaPublicacion;
        this.precio=precio;
    }

}
