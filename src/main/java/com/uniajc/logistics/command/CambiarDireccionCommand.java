
package com.uniajc.logistics.command;

import com.uniajc.logistics.model.Pedido;

public class CambiarDireccionCommand implements Comando {

    private final Pedido pedido;
    private final String nuevaDireccion;
    private String direccionAnterior;
    private boolean ejecutado;

    public CambiarDireccionCommand(Pedido pedido,
                                   String nuevaDireccion) {

        if (nuevaDireccion == null || nuevaDireccion.isBlank()) {
            throw new IllegalArgumentException(
                "La direccion no puede estar vacia"
            );
        }

        this.pedido = pedido;
        this.nuevaDireccion = nuevaDireccion;
    }

    @Override
    public void ejecutar() {

        pedido.getEstado().validarModificacionAdministrativa();

        if (ejecutado) {
            throw new IllegalStateException(
                "El comando ya fue ejecutado"
            );
        }

        direccionAnterior = pedido.getDireccionEntrega();
        pedido.setDireccionEntrega(nuevaDireccion);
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

        pedido.setDireccionEntrega(direccionAnterior);
        ejecutado = false;
    }
}
