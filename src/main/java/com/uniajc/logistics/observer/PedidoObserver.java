package com.uniajc.logistics.state;

import com.uniajc.logistics.exception.TransicionInvalidaException;

/**
 * Comportamiento por defecto: toda operación es inválida. Cada estado concreto
 * sobrescribe únicamente las transiciones que SÍ permite, así no hace falta
 * ningún if/switch para decidir qué está prohibido.
 */
abstract class EstadoBase implements EstadoPedido {

    @Override
    public String nombre() {
        return getClass().getSimpleName();
    }

    @Override
    public void pagar(ContextoEstado contexto) {
        throw rechazar("pagar");
    }

    @Override
    public void preparar(ContextoEstado contexto) {
        throw rechazar("preparar");
    }

    @Override
    public void enviar(ContextoEstado contexto) {
        throw rechazar("enviar");
    }

    @Override
    public void entregar(ContextoEstado contexto) {
        throw rechazar("entregar");
    }

    @Override
    public void cancelar(ContextoEstado contexto) {
        throw rechazar("cancelar");
    }

    private TransicionInvalidaException rechazar(String operacion) {
        return new TransicionInvalidaException(
                "No se puede " + operacion + " un pedido en estado " + nombre());
    }

    @Override
    public String toString() {
        return nombre();
    }
}

