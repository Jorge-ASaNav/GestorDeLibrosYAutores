package com.libreria.GestorDeLibros.controlador;

import com.libreria.GestorDeLibros.dto.AutorDTO;
import com.libreria.GestorDeLibros.excepciones.AutorNoEncontradoException;
import com.libreria.GestorDeLibros.mappers.AutorMapper;
import com.libreria.GestorDeLibros.modelo.Autor;
import com.libreria.GestorDeLibros.servicio.IAutorServicio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api-libros/v1")
public class AutorControlador {

    private final IAutorServicio servicio;

    public AutorControlador(IAutorServicio servicio){
        this.servicio=servicio;
    }

    @Operation(summary = "Obtiene todos los autores", description = "Devuelve una lista de todos los autores registrados en el sistema.")
    @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    @GetMapping("/autor")
    public ResponseEntity<List<AutorDTO>> listadoDeAutores(){
        List<AutorDTO> autores=servicio.listarAutores()
                .stream()
                .map(AutorMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(autores);
    }

    @Operation(summary = "Obtiene un autor", description = "Devuelve los datos de unn autor buscado por su ID.")
    @GetMapping("/autor/{id}")
    public ResponseEntity<AutorDTO> buscarAutorPorId(@Valid @PathVariable Integer id){
        Autor autor=servicio.buscarAutorPorId(id).orElseThrow(()->new AutorNoEncontradoException("No hay autor con id:"+id));
        return ResponseEntity.ok(AutorMapper.toDTO(autor));
    }

    @Operation(summary = "Obtiene un autor", description = "Devuelve los datos de un autor buscado por su nombre")
    @GetMapping("/autor/buscar")
    public ResponseEntity<List<AutorDTO>> buscarAutorPorNombre(@Valid @RequestParam("nombre") String nombre){
        List<AutorDTO> autor=servicio.buscarPorNombre(nombre)
                .stream()
                .map(AutorMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(autor);
    }

    @Operation(summary = "Agrega un autor", description = "Agrega al sistema los datos de un autor nuevo")
    @PostMapping("/autor")
    public ResponseEntity<AutorDTO> agregarAutor(@Valid @RequestBody Autor autor){
        Autor guardado=servicio.agregarAutor(autor);
        return ResponseEntity.ok(AutorMapper.toDTO(guardado));
    }

    @Operation(summary = "Actualiza los datos de un autor", description = "Actualiza los datos de un autor existente basandose en su id")
    @PutMapping("/autor/{id}")
    public ResponseEntity<AutorDTO> actualizarAutor(@Valid @PathVariable Integer id,@Valid @RequestBody Autor autor){
        Autor actualizado=servicio.actualizarAutor(id,autor);
        return ResponseEntity.ok(AutorMapper.toDTO(actualizado));
    }

    @Operation(summary = "Elimina un autor", description = "Elimina del sistema un autor basandose en su id")
    @DeleteMapping("/autor/{id}")
    public ResponseEntity<Map<String,Boolean>> borrarAutor(@PathVariable Integer id){
        return servicio.buscarAutorPorId(id).map(autor->{
            Map<String,Boolean> respuesta=new HashMap<>();
            servicio.borrarAutorPorId(id);
            respuesta.put("Eliminado",Boolean.TRUE);
            return ResponseEntity.ok(respuesta);
        }).orElseThrow(()->new AutorNoEncontradoException("No se encontró el autor"));
    }


}
