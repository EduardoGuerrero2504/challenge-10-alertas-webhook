package ar.edu.undec.curso.exception;

public class InscripcionInvalidaException extends RuntimeException {
    public InscripcionInvalidaException(String mensaje) {
        super(mensaje);
    }
}
