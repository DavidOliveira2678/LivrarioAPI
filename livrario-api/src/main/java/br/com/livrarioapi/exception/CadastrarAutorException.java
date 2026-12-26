package br.com.livrarioapi.exception;

public class CadastrarAutorException extends RuntimeException{
    public CadastrarAutorException(String message) {
        super(message);
    }

    public CadastrarAutorException(String message, Throwable cause) {
        super(message, cause);
    }
}
