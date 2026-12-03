package com.uniajc.logistics.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Genera la orden de alistamiento. Debe suscribirse con
 * pedido.suscribirA(Pagado.class, bodega): así solo se activa al pagar.
 */
public class BodegaListener implements PedidoObserver {

    private final List<String> ordenesDeAlistamiento = new ArrayList<>();

    @Override
    public void alCambiarEstado(EventoCambioEstado evento) {
        ordenesDeAlistamiento.add("ORDEN-ALISTAMIENTO para pedido " + evento.pedidoId());
    }

    public List<String> getOrdenesDeAlistamiento() {
        return List.copyOf(ordenesDeAlistamiento);
    }
}

