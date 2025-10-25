package com.libreria.GestorDeLibros.controlador;


import com.libreria.GestorDeLibros.dto.CrearLibroDTO;
import com.libreria.GestorDeLibros.dto.LibroDTO;
import com.libreria.GestorDeLibros.excepciones.AutorNoEncontradoException;
import com.libreria.GestorDeLibros.excepciones.LibroNoEncontradoException;
import com.libreria.GestorDeLibros.excepciones.ListaVaciaException;
import com.libreria.GestorDeLibros.mappers.LibroMapper;
import com.libreria.GestorDeLibros.modelo.Autor;
import com.libreria.GestorDeLibros.modelo.Libro;
import com.libreria.GestorDeLibros.repositorio.LibroRepositorio;
import com.libreria.GestorDeLibros.servicio.AutorServicio;
import com.libreria.GestorDeLibros.servicio.LibroServicio;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api-libros/v1")
public class LibroControlador {

    private final LibroServicio servicio;
    private final AutorServicio autorServicio;
    public LibroControlador(LibroServicio servicio, AutorServicio autorServicio){

        this.servicio=servicio;
        this.autorServicio=autorServicio;
    }

    @Operation(summary = "Obtiene la lista de libros", description = "Devuelve una lista con todos los libros del sistema")
    @GetMapping("/libros")
    public ResponseEntity<List<LibroDTO>> listadoDeLibros(){
        List<LibroDTO> libros=servicio.listarLibros()
                .stream()
                .map(LibroMapper::toDTO)
                .collect(Collectors.toList());
        if(libros.isEmpty()){
            throw new ListaVaciaException("No hay elementos agregados");
        }
        return ResponseEntity.ok(libros);
    }

    @Operation(summary = "Obtiene un libro por ID", description = "Obtiene los datos de un libro existente por id")
    @GetMapping("/libros/{id}")
    public ResponseEntity<LibroDTO> buscarLibroPorId(@Valid @PathVariable Integer id){
        return ResponseEntity.ok(LibroMapper.toDTO(servicio.buscarLibroPorId(id).orElseThrow(()->new LibroNoEncontradoException("No hay libro con id:"+id))));
    }

    @Operation(summary = "Crea un libro", description = "Agrega al sistema los datos de un libro")
    @PostMapping("/libros")
    public ResponseEntity<LibroDTO> agregarLibro(@Valid @RequestBody CrearLibroDTO libro){
        Libro nuevoLibro=LibroMapper.fromDTO(libro);
        Libro libroGuardado=servicio.agregarLibro(nuevoLibro,libro.getIdAutor());
        return ResponseEntity.ok(LibroMapper.toDTO(libroGuardado));
    }

    @Operation(summary = "Actualiza los datos de un libro", description = "Actualiza los datos de un libro existente basandose en su id")
    @PutMapping("/libros/{id}")
    public ResponseEntity<LibroDTO> actualizarLibro(@Valid @PathVariable Integer id,@Valid @RequestBody CrearLibroDTO libro){
        Autor autor=autorServicio.buscarAutorPorId(libro.getIdAutor()).orElseThrow(()->new AutorNoEncontradoException("No hay autor relacionado"));
        Libro actualizado=LibroMapper.toEntity(libro,autor);
        Libro libroGUardado=servicio.actualizarLibro(id,actualizado);
        return ResponseEntity.ok(LibroMapper.toDTO(libroGUardado));
    }
    @Operation(summary = "Borra un libro", description = "Borra un libro existente del sistema")
    @DeleteMapping("/libros/{id}")
    public ResponseEntity<Map<String,Boolean>> borrarLibro(@Valid @PathVariable Integer id){
        return servicio.buscarLibroPorId(id).map(libro->{
            servicio.borrarLibroPorId(id);
            Map<String,Boolean> respuesta=new HashMap<>();
            respuesta.put("Eliminado",Boolean.TRUE);
            return ResponseEntity.ok(respuesta);
        }).orElseThrow(()->new LibroNoEncontradoException("No existe el libro con id:"+id));
    }

    @Operation(summary = "Obtiene libros por precio.", description = "Devuelve una lista de libros entre un rango Min y Max de precio")
    @GetMapping("/libros/precio")
    public ResponseEntity<List<LibroDTO>> listaLibrosPorRangoPrecio(@Valid @RequestParam("min") double min,@Valid @RequestParam("max") double max){
        List<LibroDTO> listado=servicio.listaLibrosPorRangoPrecio(min,max)
                .stream()
                .map(LibroMapper::toDTO)
                .collect(Collectors.toList());
        if (listado.isEmpty()){
            throw new ListaVaciaException("No hay libros en este rango de precio");
        }
        return ResponseEntity.ok(listado);
    }

    @Operation(summary = "Devuelve los libros de un autor", description = "Devuelve los libros que están registrados por un autor")
    @GetMapping("/libros/autor")
    public ResponseEntity<List<LibroDTO>> listarLibrosPorAutor(@Valid @RequestParam("nombre") String nombre){
        List<LibroDTO> listado=servicio.listarLibrosPorAutor(nombre)
                .stream()
                .map(LibroMapper::toDTO)
                .collect(Collectors.toList());
        if (listado.isEmpty()){
            throw new ListaVaciaException("No hay libros");
        }
        return ResponseEntity.ok(listado);
    }

}
