package com.uniajc.logistics.observer;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/** Simula el envío de correo/push al cliente con el nuevo estado. */
public class ClienteNotificador implements PedidoObserver {

    private final Consumer<String> canal;
    private final List<String> mensajesEnviados = new ArrayList<>();

    public ClienteNotificador() {
        this(System.out::println);
    }

    public ClienteNotificador(Consumer<String> canal) {
        this.canal = canal;
    }

    @Override
    public void alCambiarEstado(EventoCambioEstado evento) {
        String mensaje = "[EMAIL a " + evento.emailCliente() + "] Tu pedido "
                + evento.pedidoId() + " ahora está: " + evento.estadoNuevo().nombre();
        mensajesEnviados.add(mensaje);
        canal.accept(mensaje);
    }

    public List<String> getMensajesEnviados() {
        return List.copyOf(mensajesEnviados);
    }
}
