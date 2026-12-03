package com.uniajc.logistics.validation;

import com.uniajc.logistics.model.Pedido;

import java.util.Optional;

/**
 * Rechaza pedidos cuyo monto supera un umbral sospechoso cuando el cliente
 * no tiene historial previo. Se evalúa sobre el subtotal de los productos,
 * porque el envío todavía puede cambiar.
 */
public class ValidadorFraude extends ValidadorPedido {

    private final double umbral;
    private final HistorialClientes historial;

    public ValidadorFraude(double umbral, HistorialClientes historial) {
        this.umbral = umbral;
        this.historial = historial;
    }

    @Override
    protected Optional<String> motivoDeRechazo(Pedido pedido) {
        return Optional.of(pedido)
                .filter(p -> p.calcularSubtotal() > umbral)
                .filter(p -> !historial.tieneHistorial(p.getCliente().id()))
                .map(p -> "Posible fraude: monto " + p.calcularSubtotal()
                        + " supera el umbral " + umbral
                        + " y el cliente " + p.getCliente().id() + " no tiene historial");
    }
}
