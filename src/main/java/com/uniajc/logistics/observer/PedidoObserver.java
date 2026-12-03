package com.uniajc.logistics.observer;

@FunctionalInterface
public interface PedidoObserver {

    void alCambiarEstado(EventoCambioEstado evento);
}
