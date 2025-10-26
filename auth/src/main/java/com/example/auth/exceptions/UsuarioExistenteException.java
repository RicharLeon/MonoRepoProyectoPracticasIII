package com.example.auth.exceptions;

public class UsuarioExistenteException extends RuntimeException {
    public UsuarioExistenteException() {
        super();
    }

    public UsuarioExistenteException(String message) {
        super(message);
    }

    public UsuarioExistenteException(String message, Throwable cause) {
        super(message, cause);
    }
}
