package br.com.livrarioapi.exception;

public class AtualizarAutorException extends RuntimeException{
    public AtualizarAutorException(String message) {
        super(message);
    }

    public AtualizarAutorException(String message, Throwable cause) {
        super(message, cause);
    }
}
