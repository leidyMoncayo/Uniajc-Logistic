
package com.uniajc.logistics.command;

import java.util.ArrayDeque;
import java.util.Deque;

public class HistorialComandos {

    private final Deque<Comando> historial = new ArrayDeque<>();

    public void ejecutar(Comando comando) {

        comando.ejecutar();
        historial.push(comando);
    }

    public void deshacer() {

        if (historial.isEmpty()) {
            throw new IllegalStateException(
                "No hay comandos para deshacer"
            );
        }

        Comando comando = historial.peek();

        comando.deshacer();

        historial.pop();
    }

    public boolean puedeDeshacer() {
        return !historial.isEmpty();
    }

    public int cantidadComandos() {
        return historial.size();
    }
}
