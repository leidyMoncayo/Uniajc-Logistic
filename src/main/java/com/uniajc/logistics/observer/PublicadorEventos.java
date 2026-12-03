package com.uniajc.logistics.observer;

import com.uniajc.logistics.state.EstadoPedido;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Sujeto del patrón Observer. Admite dos tipos de suscripción:
 * - global: recibe todas las transiciones;
 * - por estado destino: recibe solo las transiciones hacia ese estado
 *   (así BodegaListener se activa únicamente en Pagado, sin ningún if).
 */
public class PublicadorEventos {

    private final List<PedidoObserver> globales = new ArrayList<>();
    private final Map<Class<? extends EstadoPedido>, List<PedidoObserver>> porEstado = new HashMap<>();

    public void suscribir(PedidoObserver observador) {
        globales.add(observador);
    }

    public void suscribirA(Class<? extends EstadoPedido> estadoDestino, PedidoObserver observador) {
        porEstado.computeIfAbsent(estadoDestino, clave -> new ArrayList<>()).add(observador);
    }

    public void publicar(EventoCambioEstado evento) {
        globales.forEach(o -> o.alCambiarEstado(evento));
        porEstado.getOrDefault(evento.estadoNuevo().getClass(), List.of())
                .forEach(o -> o.alCambiarEstado(evento));
    }
}
