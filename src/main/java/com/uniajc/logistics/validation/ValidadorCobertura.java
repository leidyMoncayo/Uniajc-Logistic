package com.uniajc.logistics.validation;

import com.uniajc.logistics.model.Pedido;

import java.util.Optional;

/** Rechaza el pedido si no existe ruta logística hacia la dirección de entrega. */
public class ValidadorCobertura extends ValidadorPedido {

    private final RedLogistica red;

    public ValidadorCobertura(RedLogistica red) {
        this.red = red;
    }

    @Override
    protected Optional<String> motivoDeRechazo(Pedido pedido) {
        return Optional.of(pedido)
                .filter(p -> !red.tieneRuta(p.getDireccionEntrega()))
                .map(p -> "Sin cobertura logística hacia '" + p.getDireccionEntrega() + "'");
    }
}
