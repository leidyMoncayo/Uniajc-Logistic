package com.uniajc.logistics.validation;

import com.uniajc.logistics.model.Pedido;

import java.util.Optional;

/** Rechaza el pedido si algún producto no tiene unidades suficientes. */
public class ValidadorStock extends ValidadorPedido {

    private final Inventario inventario;

    public ValidadorStock(Inventario inventario) {
        this.inventario = inventario;
    }

    @Override
    protected Optional<String> motivoDeRechazo(Pedido pedido) {
        return pedido.getItems().stream()
                .filter(item -> inventario.unidadesDisponibles(item.producto().nombre()) < item.cantidad())
                .findFirst()
                .map(item -> "Stock insuficiente para '" + item.producto().nombre()
                        + "': solicitado " + item.cantidad()
                        + ", disponible " + inventario.unidadesDisponibles(item.producto().nombre()));
    }
}
