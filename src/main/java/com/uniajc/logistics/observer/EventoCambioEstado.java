package com.uniajc.logistics.observer;

import com.uniajc.logistics.state.EstadoPedido;

import java.time.LocalDateTime;

/**
 * Evento inmutable emitido en cada transición exitosa. Lleva solo identificadores
 * (no el Pedido) para que el paquete observer no dependa de model.
 */
public record EventoCambioEstado(
        String pedidoId,
        String emailCliente,
        EstadoPedido estadoAnterior,
        EstadoPedido estadoNuevo,
        LocalDateTime momento) {

    public static EventoCambioEstado de(String pedidoId, String emailCliente,
                                        EstadoPedido anterior, EstadoPedido nuevo) {
        return new EventoCambioEstado(pedidoId, emailCliente, anterior, nuevo, LocalDateTime.now());
    }
}
