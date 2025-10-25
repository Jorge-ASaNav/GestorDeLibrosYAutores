package com.libreria.GestorDeLibros.excepciones;

public class ListaVaciaException extends RuntimeException {
    public ListaVaciaException(String message) {
        super(message);
    }
}
