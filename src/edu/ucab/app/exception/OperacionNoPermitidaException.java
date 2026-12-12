package edu.ucab.app.exception;

public class OperacionNoPermitidaException extends NegocioException {
    public OperacionNoPermitidaException(String mensaje) {
        super(mensaje);
    }
}
