package com.example.bk.exceptions;

public class CompteBancaireNotFoundException extends RuntimeException {
    public CompteBancaireNotFoundException(String message) {
        super(message);
    }
}
