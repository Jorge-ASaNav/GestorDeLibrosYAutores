package com.libreria.GestorDeLibros.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@Table(name="autor")
public class Autor {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idautor;

    @NotBlank
    private String nombre;

    @Email
    @Column(unique = true)
    private String email;


    @Past
    @Column(name = "fechaNacimiento")
    private LocalDate fechaNacimiento;

    @OneToMany(mappedBy = "autor",cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    private List<Libro> libros=new ArrayList<>();

    public Autor(Integer idautor,String nombre,String email,LocalDate fechaNacimiento){
        this.idautor=idautor;
        this.nombre=nombre;
        this.email=email;
        this.fechaNacimiento=fechaNacimiento;
    }

}

