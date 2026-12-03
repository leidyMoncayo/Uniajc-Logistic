package com.uniajc.logistics.observer;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/** Historial de auditoría: marca de tiempo, estado anterior y estado nuevo. */
public class AuditoriaLogger implements PedidoObserver {

    public record Registro(String pedidoId, LocalDateTime momento, String estadoAnterior, String estadoNuevo) {
    }

    private final List<Registro> historial = new ArrayList<>();

    @Override
    public void alCambiarEstado(EventoCambioEstado evento) {
        historial.add(new Registro(
                evento.pedidoId(),
                evento.momento(),
                evento.estadoAnterior().nombre(),
                evento.estadoNuevo().nombre()));
    }

    public List<Registro> getHistorial() {
        return List.copyOf(historial);
    }
}