
package com.uniajc.logistics.state;

import com.uniajc.logistics.exception.TransicionInvalidaException;

public interface EstadoPedido {

    String nombre();

    void pagar(ContextoEstado contexto);

    void preparar(ContextoEstado contexto);

    void enviar(ContextoEstado contexto);

    void entregar(ContextoEstado contexto);

    void cancelar(ContextoEstado contexto);

    default void validarModificacionAdministrativa() {
        throw new TransicionInvalidaException(
            "No se puede modificar un pedido en estado " + nombre()
        );
        
    }
    default void validarCambioEstrategia() {
    throw new TransicionInvalidaException(
        "No se puede cambiar el envio en estado " + nombre()
        );
    }
}
