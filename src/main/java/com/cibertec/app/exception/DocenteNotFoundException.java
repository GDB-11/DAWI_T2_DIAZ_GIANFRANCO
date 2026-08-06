package com.cibertec.app.exception;

public class DocenteNotFoundException extends RuntimeException {

    public DocenteNotFoundException(Long id) {
        super("Docente no encontrado con id: " + id);
    }
}
