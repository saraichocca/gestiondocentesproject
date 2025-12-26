package com.gestiondocentes.exception;

public class DocenteNotFoundException extends RuntimeException {
    public DocenteNotFoundException(String message) {
        super(message);
    }
}
