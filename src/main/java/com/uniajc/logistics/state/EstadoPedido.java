package com.uniajc.logistics.state;

/**
 * Interfaz del patrón State. Cada operación del ciclo de vida del pedido se
 * delega en el estado actual, que decide si es válida y a qué estado pasa.
 */
public interface EstadoPedido {

    String nombre();

    void pagar(ContextoEstado contexto);

    void preparar(ContextoEstado contexto);

    void enviar(ContextoEstado contexto);

    void entregar(ContextoEstado contexto);

    void cancelar(ContextoEstado contexto);
}
