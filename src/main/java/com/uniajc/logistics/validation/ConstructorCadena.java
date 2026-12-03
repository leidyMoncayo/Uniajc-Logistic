package com.uniajc.logistics.validation;

import com.uniajc.logistics.model.Pedido;

import java.util.Optional;

/**

 * La cadena empieza con un eslabón que siempre aprueba, de modo que una
 * cadena vacía es válida y el código no necesita comprobar si está vacía.
 */
public class ConstructorCadena {

    private final ValidadorPedido cabeza = new ValidadorInicial();
    private ValidadorPedido cola = cabeza;

    public ConstructorCadena agregar(ValidadorPedido validador) {
        cola = cola.setSiguiente(validador);
        return this;
    }

    public ValidadorPedido construir() {
        return cabeza;
    }

    private static class ValidadorInicial extends ValidadorPedido {
        @Override
        protected Optional<String> motivoDeRechazo(Pedido pedido) {
            return Optional.empty();
        }
    }
}
