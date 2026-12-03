
package com.uniajc.logistics.command;

import com.uniajc.logistics.model.Pedido;

public class AplicarDescuentoCommand implements Comando {

    private final Pedido pedido;
    private final double nuevoDescuento;
    private double descuentoAnterior;
    private boolean ejecutado;

    public AplicarDescuentoCommand(Pedido pedido,
                                  double nuevoDescuento) {

        if (!Double.isFinite(nuevoDescuento) || nuevoDescuento < 0) {
            throw new IllegalArgumentException(
                "El descuento debe ser un valor positivo o cero"
            );
        }

        this.pedido = pedido;
        this.nuevoDescuento = nuevoDescuento;
    }

    @Override
    public void ejecutar() {

        pedido.getEstado().validarModificacionAdministrativa();

        if (ejecutado) {
            throw new IllegalStateException(
                "El comando ya fue ejecutado"
            );
        }

        descuentoAnterior = pedido.getDescuento();

        pedido.setDescuento(nuevoDescuento);

        ejecutado = true;
    }

    @Override
    public void deshacer() {

        pedido.getEstado().validarModificacionAdministrativa();

        if (!ejecutado) {
            throw new IllegalStateException(
                "El comando no ha sido ejecutado"
            );
        }

        pedido.setDescuento(descuentoAnterior);

        ejecutado = false;
    }
}
