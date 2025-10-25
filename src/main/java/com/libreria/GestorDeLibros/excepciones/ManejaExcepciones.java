/*package com.libreria.GestorDeLibros.excepciones;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ManejaExcepciones {

    @ExceptionHandler(AutorNoEncontradoException.class)
    public ResponseEntity<Map<String,Object>> manejaAutorNoEncontradoException(AutorNoEncontradoException e){
        Map<String,Object> respuesta=new HashMap<>();
        respuesta.put("timestamp", LocalDateTime.now());
        respuesta.put("error", HttpStatus.NOT_FOUND.value());
        respuesta.put("description",e.getMessage());
        return new ResponseEntity<>(respuesta,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(LibroNoEncontradoException.class)
    public ResponseEntity<Map<String,Object>> manejaLibroNoEncontradoException(LibroNoEncontradoException e){
        Map<String,Object> respuesta=new HashMap<>();
        respuesta.put("timestamp", LocalDateTime.now());
        respuesta.put("error", HttpStatus.NOT_FOUND.value());
        respuesta.put("description",e.getMessage());
        return new ResponseEntity<>(respuesta,HttpStatus.NOT_FOUND);
    }


}
*/