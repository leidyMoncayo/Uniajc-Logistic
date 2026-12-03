package com.uniajc.logistics.state;

/**
 * Vista mínima del pedido que ven los estados. Los estados solo pueden pedir
 * una transición; no conocen la clase Pedido (evita dependencia circular
 * entre los paquetes model y state).
 */
public interface ContextoEstado {

    void transicionarA(EstadoPedido nuevoEstado);
}
