package com.uniajc.logistics.exception;

/**
 * Excepción de dominio: se lanza cuando se intenta una transición de estado
 * que las reglas de negocio del pedido no permiten.
 */
public class TransicionInvalidaException extends RuntimeException {

    public TransicionInvalidaException(String mensaje) {
        super(mensaje);
    }
}

