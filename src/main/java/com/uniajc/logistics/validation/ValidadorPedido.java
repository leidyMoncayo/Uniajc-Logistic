package com.uniajc.logistics.validation;

import com.uniajc.logistics.model.Pedido;

import java.util.Optional;


public abstract class ValidadorPedido {

    private ValidadorPedido siguiente;

    /** Enlaza el siguiente eslabón y lo devuelve, para poder encadenar llamadas. */
    public ValidadorPedido setSiguiente(ValidadorPedido siguiente) {
        this.siguiente = siguiente;
        return siguiente;
    }

    public final ResultadoValidacion validar(Pedido pedido) {
        return motivoDeRechazo(pedido)
                .map(ResultadoValidacion::rechazado)
                .orElseGet(() -> validarEnSiguiente(pedido));
    }

    private ResultadoValidacion validarEnSiguiente(Pedido pedido) {
        return Optional.ofNullable(siguiente)
                .map(eslabon -> eslabon.validar(pedido))
                .orElseGet(ResultadoValidacion::exitoso);
    }

    /** @return el motivo del rechazo, o vacío si este eslabón aprueba el pedido. */
    protected abstract Optional<String> motivoDeRechazo(Pedido pedido);
}
